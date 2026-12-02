package com.mycompany.myostockmanagement.dao;

import com.mycompany.myostockmanagement.db.DBConnection;
import com.mycompany.myostockmanagement.model.IssuanceItem;
import com.mycompany.myostockmanagement.model.StockIssuanceModel;
import java.sql.*;
import java.util.*;

/** Persists a stock issuance header and rack-level item lines atomically. */
public class StockIssuanceDAO {
    public record ProductOption(int id, String code, String name, int available) {
        @Override public String toString() { return code + " - " + name; }
    }

    public List<ProductOption> findProducts() throws SQLException {
        List<ProductOption> rows = new ArrayList<>();
        String sql = "SELECT product_id, product_code, product_name, quantity FROM products ORDER BY product_name";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {
            while (r.next()) rows.add(new ProductOption(r.getInt("product_id"), r.getString("product_code"),
                    r.getString("product_name"), r.getInt("quantity")));
        }
        return rows;
    }

    public int findUserId(String employeeId) throws SQLException {
        String sql = "SELECT user_id FROM users WHERE employee_id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, employeeId);
            try (ResultSet r = p.executeQuery()) { if (r.next()) return r.getInt(1); }
        }
        throw new SQLException("Signed-in employee was not found. Please sign in again.");
    }

    public String nextReference() throws SQLException {
        String sql = "SELECT COALESCE(MAX(issuance_id), 0) + 1 FROM stock_issuances";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {
            r.next();
            return String.format("ISS-%04d", r.getInt(1));
        }
    }

    /** Rechecks stock under row locks, allocates quantities across racks, writes ledger entries and commits once. */
    public void post(StockIssuanceModel issuance) throws SQLException {
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                int issuanceId;
                String insertHeader = "INSERT INTO stock_issuances(issuance_no, issuance_date, issued_to, purpose, issued_by, status) VALUES(?,?,?,?,?,'Posted')";
                try (PreparedStatement p = c.prepareStatement(insertHeader, Statement.RETURN_GENERATED_KEYS)) {
                    p.setString(1, issuance.referenceNo());
                    p.setDate(2, java.sql.Date.valueOf(issuance.issuanceDate()));
                    p.setString(3, issuance.issuedTo());
                    p.setString(4, issuance.purpose());
                    p.setInt(5, issuance.issuedByUserId());
                    p.executeUpdate();
                    try (ResultSet keys = p.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("Could not create stock issuance header.");
                        issuanceId = keys.getInt(1);
                    }
                }

                Set<Integer> seen = new HashSet<>();
                for (IssuanceItem item : issuance.items()) {
                    if (!seen.add(item.productId())) throw new SQLException("A product can only appear once in an issuance: " + item.productName());
                    if (item.issueQty() <= 0) throw new SQLException("Issue quantity must be greater than zero for " + item.productName());

                    int productQty;
                    try (PreparedStatement p = c.prepareStatement("SELECT quantity FROM products WHERE product_id=? FOR UPDATE")) {
                        p.setInt(1, item.productId());
                        try (ResultSet r = p.executeQuery()) {
                            if (!r.next()) throw new SQLException("Product not found: " + item.productName());
                            productQty = r.getInt(1);
                        }
                    }
                    if (productQty < item.issueQty()) {
                        throw new SQLException("Insufficient stock for " + item.productName() + ". Available: " + productQty + ", requested: " + item.issueQty());
                    }

                    List<int[]> rackRows = new ArrayList<>();
                    int rackTotal = 0;
                    String rackSql = "SELECT inventory_id, rack_id, quantity FROM inventory WHERE product_id=? AND quantity>0 ORDER BY quantity DESC, inventory_id FOR UPDATE";
                    try (PreparedStatement p = c.prepareStatement(rackSql)) {
                        p.setInt(1, item.productId());
                        try (ResultSet r = p.executeQuery()) {
                            while (r.next()) {
                                int qty = r.getInt("quantity");
                                rackRows.add(new int[]{r.getInt("inventory_id"), r.getInt("rack_id"), qty});
                                rackTotal += qty;
                            }
                        }
                    }
                    if (rackTotal < item.issueQty()) {
                        throw new SQLException("Rack-level inventory for " + item.productName() + " is " + rackTotal
                                + " but the product total is " + productQty + ". Reconcile the stock before issuing.");
                    }

                    int remaining = item.issueQty();
                    for (int[] rack : rackRows) {
                        if (remaining == 0) break;
                        int take = Math.min(remaining, rack[2]);
                        try (PreparedStatement p = c.prepareStatement("UPDATE inventory SET quantity=quantity-? WHERE inventory_id=? AND quantity>=?")) {
                            p.setInt(1, take); p.setInt(2, rack[0]); p.setInt(3, take);
                            if (p.executeUpdate() != 1) throw new SQLException("Stock changed while issuing " + item.productName() + ". Refresh and retry.");
                        }
                        try (PreparedStatement p = c.prepareStatement("INSERT INTO stock_issuance_items(issuance_id, product_id, rack_id, quantity) VALUES(?,?,?,?)")) {
                            p.setInt(1, issuanceId); p.setInt(2, item.productId()); p.setInt(3, rack[1]); p.setInt(4, take); p.executeUpdate();
                        }
                        try (PreparedStatement p = c.prepareStatement("INSERT INTO stock_movements(product_id, rack_id, user_id, movement_type, quantity, reference_no, remarks) VALUES(?,?,?,'OUT',?,?,?)")) {
                            p.setInt(1, item.productId()); p.setInt(2, rack[1]); p.setInt(3, issuance.issuedByUserId());
                            p.setInt(4, take); p.setString(5, issuance.referenceNo());
                            p.setString(6, "Stock issuance to " + issuance.issuedTo() + ". " + issuance.purpose());
                            p.executeUpdate();
                        }
                        remaining -= take;
                    }
                    if (remaining > 0) throw new SQLException("Not enough rack-level stock for " + item.productName() + ".");

                    try (PreparedStatement p = c.prepareStatement("UPDATE products SET quantity=quantity-? WHERE product_id=? AND quantity>=?")) {
                        p.setInt(1, item.issueQty()); p.setInt(2, item.productId()); p.setInt(3, item.issueQty());
                        if (p.executeUpdate() != 1) throw new SQLException("Product stock changed while issuing " + item.productName() + ".");
                    }
                }
                c.commit();
            } catch (SQLException | RuntimeException ex) {
                c.rollback();
                throw ex;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }
}

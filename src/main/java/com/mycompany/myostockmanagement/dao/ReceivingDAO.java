package com.mycompany.myostockmanagement.dao;

import com.mycompany.myostockmanagement.db.DBConnection;
import com.mycompany.myostockmanagement.model.ReceivingItemModel;
import com.mycompany.myostockmanagement.model.ReceivingModel;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Database operations for a goods-receiving header and its one-to-many items. */
public class ReceivingDAO {

    public boolean saveReceiving(ReceivingModel receiving, List<ReceivingItemModel> items) throws SQLException {
        String headerSql = "INSERT INTO goods_receiving "
                + "(reference_no, supplier_id, supplier_name, delivery_reference, delivery_date, rack_id, received_by, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String itemSql = "INSERT INTO goods_receiving_items "
                + "(receiving_id, product_id, delivered_qty, accepted_qty, rejected_qty, remarks) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                int receivingId;
                try (PreparedStatement header = conn.prepareStatement(headerSql, Statement.RETURN_GENERATED_KEYS)) {
                    header.setString(1, receiving.getReferenceNo());
                    header.setInt(2, receiving.getSupplierId());
                    header.setString(3, receiving.getSupplier());
                    header.setString(4, receiving.getDeliveryReference());
                    header.setDate(5, Date.valueOf(receiving.getDeliveryDate()));
                    header.setInt(6, receiving.getRackId());
                    header.setInt(7, receiving.getReceivedBy());
                    header.setString(8, receiving.getStatus());
                    header.executeUpdate();
                    try (ResultSet keys = header.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("The receiving header ID was not generated.");
                        receivingId = keys.getInt(1);
                    }
                }

                try (PreparedStatement item = conn.prepareStatement(itemSql)) {
                    for (ReceivingItemModel line : items) {
                        item.setInt(1, receivingId);
                        item.setInt(2, line.getProductId());
                        item.setInt(3, line.getDeliveredQty());
                        item.setInt(4, line.getAcceptedQty());
                        item.setInt(5, line.getRejectedQty());
                        item.setString(6, line.getRemarks());
                        item.addBatch();
                    }
                    item.executeBatch();
                }
                conn.commit();
                receiving.setReceivingId(receivingId);
                return true;
            } catch (SQLException | RuntimeException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public List<ReceivingModel> getAllReceiving() throws SQLException {
        List<ReceivingModel> rows = new ArrayList<>();
        String sql = "SELECT receiving_id, reference_no, supplier_name, delivery_reference, delivery_date, rack_id, received_by, status "
                + "FROM goods_receiving ORDER BY receiving_id DESC";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {
            while (r.next()) rows.add(mapHeader(r));
        }
        return rows;
    }

    public ReceivingModel getReceivingById(int id) throws SQLException {
        String sql = "SELECT receiving_id, reference_no, supplier_name, delivery_reference, delivery_date, rack_id, received_by, status "
                + "FROM goods_receiving WHERE receiving_id = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            try (ResultSet r = p.executeQuery()) { return r.next() ? mapHeader(r) : null; }
        }
    }

    private ReceivingModel mapHeader(ResultSet r) throws SQLException {
        ReceivingModel m = new ReceivingModel();
        m.setReceivingId(r.getInt("receiving_id"));
        m.setReferenceNo(r.getString("reference_no"));
        m.setSupplier(r.getString("supplier_name"));
        m.setDeliveryReference(r.getString("delivery_reference"));
        m.setDeliveryDate(r.getString("delivery_date"));
        m.setRackId(r.getInt("rack_id"));
        m.setReceivedBy(r.getInt("received_by"));
        m.setStatus(r.getString("status"));
        return m;
    }

    public List<ReceivingItemModel> getReceivingItems(int receivingId) throws SQLException {
        List<ReceivingItemModel> rows = new ArrayList<>();
        String sql = "SELECT ri.product_id, p.product_name, ri.delivered_qty, ri.accepted_qty, ri.rejected_qty, ri.remarks "
                + "FROM goods_receiving_items ri JOIN products p ON p.product_id = ri.product_id "
                + "WHERE ri.receiving_id = ? ORDER BY ri.receiving_item_id";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, receivingId);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    ReceivingItemModel item = new ReceivingItemModel();
                    item.setProductId(r.getInt("product_id"));
                    item.setProductName(r.getString("product_name"));
                    item.setDeliveredQty(r.getInt("delivered_qty"));
                    item.setAcceptedQty(r.getInt("accepted_qty"));
                    item.setRejectedQty(r.getInt("rejected_qty"));
                    item.setRemarks(r.getString("remarks"));
                    rows.add(item);
                }
            }
        }
        return rows;
    }

    public int findUserIdByEmployeeId(String employeeId) throws SQLException {
        String sql = "SELECT user_id FROM users WHERE employee_id = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, employeeId);
            try (ResultSet r = p.executeQuery()) { if (r.next()) return r.getInt(1); }
        }
        throw new SQLException("The signed-in employee account could not be found.");
    }

    public String getRackName(int rackId) throws SQLException {
        String sql = "SELECT CONCAT(rack_code, ' - ', COALESCE(rack_name, '')) FROM racks WHERE rack_id = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, rackId);
            try (ResultSet r = p.executeQuery()) { return r.next() ? r.getString(1) : "Rack #" + rackId; }
        }
    }

    public String getEmployeeName(int userId) throws SQLException {
        String sql = "SELECT f_name FROM users WHERE user_id = ?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, userId);
            try (ResultSet r = p.executeQuery()) { return r.next() ? r.getString(1) : "Unknown employee"; }
        }
    }

    public boolean submitReceiving(int id) throws SQLException { return updateStatus(id, "Draft", "Pending Review", null); }
    public boolean approveReceiving(int id) throws SQLException { return updateStatus(id, "Pending Review", "Approved", null); }

    public boolean rejectReceiving(int id, String note) throws SQLException {
        String sql = "UPDATE goods_receiving SET status='Rejected', review_note=? WHERE receiving_id=? AND status='Pending Review'";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, note); p.setInt(2, id); return p.executeUpdate() == 1;
        }
    }

    private boolean updateStatus(int id, String from, String to, String ignored) throws SQLException {
        String sql = "UPDATE goods_receiving SET status=? WHERE receiving_id=? AND status=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, to); p.setInt(2, id); p.setString(3, from); return p.executeUpdate() == 1;
        }
    }

    /** Posts accepted quantities once, atomically, to rack stock, product totals and the stock ledger. */
    public boolean postReceiving(int receivingId) throws SQLException {
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                int rackId, userId;
                String reference;
                try (PreparedStatement p = c.prepareStatement(
                        "SELECT rack_id, received_by, reference_no, status FROM goods_receiving WHERE receiving_id=? FOR UPDATE")) {
                    p.setInt(1, receivingId);
                    try (ResultSet r = p.executeQuery()) {
                        if (!r.next() || !"Approved".equals(r.getString("status"))) { c.rollback(); return false; }
                        rackId = r.getInt("rack_id"); userId = r.getInt("received_by"); reference = r.getString("reference_no");
                    }
                }

                int lineCount = 0;
                String itemSql = "SELECT product_id, accepted_qty, remarks FROM goods_receiving_items WHERE receiving_id=?";
                try (PreparedStatement p = c.prepareStatement(itemSql)) {
                    p.setInt(1, receivingId);
                    try (ResultSet r = p.executeQuery()) {
                        while (r.next()) {
                            lineCount++;
                            int productId = r.getInt("product_id");
                            int qty = r.getInt("accepted_qty");
                            String remarks = r.getString("remarks");
                            if (qty <= 0) continue;

                            try (PreparedStatement inv = c.prepareStatement(
                                    "INSERT INTO inventory(product_id,rack_id,quantity) VALUES(?,?,?) "
                                    + "ON DUPLICATE KEY UPDATE quantity=quantity+VALUES(quantity)")) {
                                inv.setInt(1, productId); inv.setInt(2, rackId); inv.setInt(3, qty); inv.executeUpdate();
                            }
                            try (PreparedStatement product = c.prepareStatement("UPDATE products SET quantity=quantity+? WHERE product_id=?")) {
                                product.setInt(1, qty); product.setInt(2, productId);
                                if (product.executeUpdate() != 1) throw new SQLException("Product not found: " + productId);
                            }
                            try (PreparedStatement movement = c.prepareStatement(
                                    "INSERT INTO stock_movements(product_id,rack_id,user_id,movement_type,quantity,reference_no,remarks) "
                                    + "VALUES(?,?,?,'IN',?,?,?)")) {
                                movement.setInt(1, productId); movement.setInt(2, rackId); movement.setInt(3, userId);
                                movement.setInt(4, qty); movement.setString(5, reference); movement.setString(6, remarks);
                                movement.executeUpdate();
                            }
                        }
                    }
                }
                if (lineCount == 0) throw new SQLException("This receipt has no item lines.");
                try (PreparedStatement p = c.prepareStatement(
                        "UPDATE goods_receiving SET status='Posted', posted_at=CURRENT_TIMESTAMP WHERE receiving_id=? AND status='Approved'")) {
                    p.setInt(1, receivingId);
                    if (p.executeUpdate() != 1) throw new SQLException("Receipt status changed before posting.");
                }
                c.commit();
                return true;
            } catch (SQLException | RuntimeException ex) {
                c.rollback();
                throw ex;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }
}

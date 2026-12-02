package com.mycompany.myostockmanagement.dao;

import com.mycompany.myostockmanagement.db.DBConnection;
import com.mycompany.myostockmanagement.model.ReportResult;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** All report queries are kept in the DAO layer. */
public class ReportsDAO {
    public ReportResult generate(String key) throws SQLException {
        return switch (key) {
            case "products" -> query("Products Registry Report",
                    new String[]{"Product Code", "Product Name", "Category", "Unit", "On Hand", "Reorder Level", "Unit Price"},
                    "SELECT product_code, product_name, category, unit, quantity, reorder_level, unit_price "
                            + "FROM products ORDER BY product_name");
            case "suppliers" -> query("Supplier Registry Report",
                    new String[]{"Supplier Code", "Supplier Name", "Contact Person", "Contact Number", "Email", "Status"},
                    "SELECT supplier_code, supplier_name, contact_person, contact_number, email, status "
                            + "FROM suppliers ORDER BY supplier_name");
            case "employees" -> query("Employee Registry Report",
                    new String[]{"Employee ID", "Username", "Full Name", "Position", "Contact Number", "Role"},
                    "SELECT employee_id, username, f_name, job_position, contact_number, role "
                            + "FROM users ORDER BY f_name");
            case "receiving" -> query("Goods Receiving Report",
                    new String[]{"Receipt No.", "Delivery Date", "Supplier", "Product Code", "Product", "Delivered", "Accepted", "Rejected", "Rack", "Status"},
                    "SELECT gr.reference_no, gr.delivery_date, gr.supplier_name, p.product_code, p.product_name, "
                            + "gri.delivered_qty, gri.accepted_qty, gri.rejected_qty, r.rack_code, gr.status "
                            + "FROM goods_receiving gr JOIN goods_receiving_items gri ON gri.receiving_id=gr.receiving_id "
                            + "JOIN products p ON p.product_id=gri.product_id JOIN racks r ON r.rack_id=gr.rack_id "
                            + "ORDER BY gr.delivery_date DESC, gr.receiving_id DESC, gri.receiving_item_id");
            case "issuance" -> query("Stock Issuance Report",
                    new String[]{"Issuance No.", "Date", "Issued To", "Purpose", "Issued By", "Product Code", "Product", "Rack", "Quantity", "Status"},
                    "SELECT si.issuance_no, si.issuance_date, si.issued_to, si.purpose, u.f_name, p.product_code, "
                            + "p.product_name, COALESCE(r.rack_code,'Unassigned'), sii.quantity, si.status "
                            + "FROM stock_issuances si JOIN users u ON u.user_id=si.issued_by "
                            + "JOIN stock_issuance_items sii ON sii.issuance_id=si.issuance_id "
                            + "JOIN products p ON p.product_id=sii.product_id LEFT JOIN racks r ON r.rack_id=sii.rack_id "
                            + "ORDER BY si.issuance_date DESC, si.issuance_id DESC, sii.issuance_item_id");
            case "adjustment" -> query("Stock Adjustment Report",
                    new String[]{"Adjustment No.", "Created At", "Rack", "Reason", "Product Code", "Product", "System Qty", "Counted Qty", "Variance", "Counted By", "Status"},
                    "SELECT sa.reference_no, sa.created_at, r.rack_code, sa.reason, p.product_code, p.product_name, "
                            + "sal.system_qty, sal.counted_qty, sal.variance, u.f_name, sa.status "
                            + "FROM stock_adjustments sa JOIN racks r ON r.rack_id=sa.rack_id "
                            + "JOIN stock_adjustment_lines sal ON sal.adjustment_id=sa.adjustment_id "
                            + "JOIN products p ON p.product_id=sal.product_id JOIN users u ON u.user_id=sa.counted_by "
                            + "ORDER BY sa.created_at DESC, sa.adjustment_id DESC, sal.line_id");
            case "transfer" -> query("Stock Transfer Report",
                    new String[]{"Transfer No.", "Transfer Date", "Source Warehouse", "Destination Warehouse", "Product Lines", "Requested By", "Approved By", "Status", "Remarks"},
                    "SELECT st.transfer_no, st.transfer_date, ws.warehouse_name, wd.warehouse_name, "
                            + "(SELECT COUNT(*) FROM stock_transfer_items x WHERE x.transfer_id=st.transfer_id), "
                            + "st.requested_by, st.approved_by, st.status, st.remarks "
                            + "FROM stock_transfers st JOIN warehouses ws ON ws.warehouse_id=st.source_warehouse_id "
                            + "JOIN warehouses wd ON wd.warehouse_id=st.destination_warehouse_id "
                            + "ORDER BY st.transfer_date DESC, st.transfer_id DESC");
            case "onhand" -> query("Stock-on-Hand Summary",
                    new String[]{"Product Code", "Product", "Category", "Rack", "Rack Qty", "Product Total", "Reorder Level", "Stock Status", "Unit Price", "Rack Stock Value"},
                    "SELECT p.product_code, p.product_name, p.category, COALESCE(r.rack_code,'Unassigned'), "
                            + "COALESCE(i.quantity,0), p.quantity, p.reorder_level, "
                            + "CASE WHEN p.quantity<=p.reorder_level THEN 'LOW STOCK' ELSE 'NORMAL' END, "
                            + "p.unit_price, COALESCE(i.quantity,0)*p.unit_price "
                            + "FROM products p LEFT JOIN inventory i ON i.product_id=p.product_id "
                            + "LEFT JOIN racks r ON r.rack_id=i.rack_id ORDER BY p.product_name, r.rack_code");
            case "ledger" -> query("Stock Movement Ledger",
                    new String[]{"Movement Date", "Movement", "Product", "Rack", "Quantity", "Employee", "Reference", "Remarks"},
                    "SELECT sm.movement_date, sm.movement_type, p.product_name, r.rack_code, sm.quantity, "
                            + "u.f_name, sm.reference_no, sm.remarks FROM stock_movements sm "
                            + "JOIN products p ON p.product_id=sm.product_id JOIN racks r ON r.rack_id=sm.rack_id "
                            + "JOIN users u ON u.user_id=sm.user_id ORDER BY sm.movement_date DESC, sm.movement_id DESC");
            default -> throw new IllegalArgumentException("Unknown report: " + key);
        };
    }

    private ReportResult query(String title, String[] columns, String sql) throws SQLException {
        List<Object[]> rows = new ArrayList<>();
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {
            while (r.next()) {
                Object[] row = new Object[columns.length];
                for (int i = 0; i < columns.length; i++) row[i] = r.getObject(i + 1);
                rows.add(row);
            }
        }
        return new ReportResult(title, columns, rows);
    }
}

package com.mycompany.myostockmanagement.dao;

import com.mycompany.myostockmanagement.db.DBConnection;
import com.mycompany.myostockmanagement.model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** DAO for the Employee Registry. */
public class EmployeeDAO {
    public List<Employee> search(String query) throws SQLException {
        List<Employee> rows = new ArrayList<>();
        String sql = "SELECT user_id, employee_id, f_name, job_position, contact_number, role "
                + "FROM users WHERE employee_id LIKE ? OR f_name LIKE ? OR job_position LIKE ? OR contact_number LIKE ? "
                + "ORDER BY user_id";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            String pattern = "%" + (query == null ? "" : query.trim()) + "%";
            for (int i = 1; i <= 4; i++) p.setString(i, pattern);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) rows.add(new Employee(r.getInt("user_id"), r.getString("employee_id"),
                        r.getString("f_name"), r.getString("job_position"), r.getString("contact_number"), r.getString("role")));
            }
        }
        return rows;
    }

    public void insert(String id, String name, String position, String phone, String role, String temporaryPassword) throws SQLException {
        String sql = "INSERT INTO users(employee_id, username, password, f_name, role, job_position, contact_number) VALUES(?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, id.trim()); p.setString(2, id.trim()); p.setString(3, temporaryPassword);
            p.setString(4, name.trim()); p.setString(5, role); p.setString(6, position.trim()); p.setString(7, phone.trim());
            p.executeUpdate();
        }
    }

    public void update(int userId, String id, String name, String position, String phone, String role) throws SQLException {
        String sql = "UPDATE users SET employee_id=?, username=?, f_name=?, job_position=?, contact_number=?, role=? WHERE user_id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, id.trim()); p.setString(2, id.trim()); p.setString(3, name.trim());
            p.setString(4, position.trim()); p.setString(5, phone.trim()); p.setString(6, role); p.setInt(7, userId);
            if (p.executeUpdate() != 1) throw new SQLException("Employee not found.");
        }
    }

    public void delete(int userId) throws SQLException {
        String usageSql = "SELECT "
                + "(SELECT COUNT(*) FROM stock_movements WHERE user_id=?) + "
                + "(SELECT COUNT(*) FROM goods_receiving WHERE received_by=?) + "
                + "(SELECT COUNT(*) FROM stock_issuances WHERE issued_by=?) + "
                + "(SELECT COUNT(*) FROM stock_adjustments WHERE counted_by=? OR approved_by=?)";
        try (Connection c = DBConnection.getConnection()) {
            try (PreparedStatement check = c.prepareStatement(usageSql)) {
                for (int i = 1; i <= 5; i++) check.setInt(i, userId);
                try (ResultSet r = check.executeQuery()) {
                    if (r.next() && r.getInt(1) > 0) {
                        throw new SQLException("Cannot delete this employee because the account is referenced by stock transactions. Keep the account for audit history.");
                    }
                }
            }
            try (PreparedStatement p = c.prepareStatement("DELETE FROM users WHERE user_id=?")) {
                p.setInt(1, userId);
                if (p.executeUpdate() != 1) throw new SQLException("Employee not found.");
            }
        }
    }
}

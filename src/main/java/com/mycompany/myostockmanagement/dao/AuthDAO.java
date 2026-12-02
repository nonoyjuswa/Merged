package com.mycompany.myostockmanagement.dao;

import com.mycompany.myostockmanagement.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Login account lookup. */
public class AuthDAO {
    public record AuthUser(String fullName, String role, String employeeId) {}

    public AuthUser authenticate(String employeeId, String password) throws SQLException {
        String sql = "SELECT f_name, role, employee_id FROM users WHERE employee_id=? AND password=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, employeeId);
            p.setString(2, password);
            try (ResultSet r = p.executeQuery()) {
                if (!r.next()) return null;
                return new AuthUser(r.getString("f_name"), r.getString("role"), r.getString("employee_id"));
            }
        }
    }
}

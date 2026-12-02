package com.mycompany.myostockmanagement.service;

import com.mycompany.myostockmanagement.dao.EmployeeDAO;
import com.mycompany.myostockmanagement.model.Employee;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.util.HexFormat;
import java.util.List;

/** Business rules for the Employee Registry. */
public class EmployeeService {
    private final EmployeeDAO dao = new EmployeeDAO();
    private final SecureRandom random = new SecureRandom();

    public List<Employee> search(String query) throws SQLException { return dao.search(query); }

    public String create(String id, String name, String position, String phone, String role) throws SQLException {
        validate(id, name, position, phone, role);
        byte[] bytes = new byte[6];
        random.nextBytes(bytes);
        String password = HexFormat.of().formatHex(bytes);
        dao.insert(id, name, position, phone, role, password);
        return password;
    }

    public void update(int userId, String id, String name, String position, String phone, String role) throws SQLException {
        if (userId < 1) throw new IllegalArgumentException("Select an employee first.");
        validate(id, name, position, phone, role);
        dao.update(userId, id, name, position, phone, role);
    }

    public void delete(int userId) throws SQLException {
        if (userId < 1) throw new IllegalArgumentException("Select an employee first.");
        dao.delete(userId);
    }

    private void validate(String id, String name, String position, String phone, String role) {
        if (blank(id) || blank(name) || blank(position) || blank(phone) || blank(role))
            throw new IllegalArgumentException("Employee number, full name, position, contact number and role are required.");
        if (!id.trim().matches("[A-Za-z0-9_-]{2,20}"))
            throw new IllegalArgumentException("Employee number must be 2-20 letters, numbers, _ or -.");
        if (name.trim().length() > 100 || position.trim().length() > 100)
            throw new IllegalArgumentException("Employee name and position must not exceed 100 characters.");
        if (!phone.trim().matches("[0-9+() .-]{7,30}"))
            throw new IllegalArgumentException("Enter a valid contact number (7-30 characters).");
        if (!"Admin".equals(role) && !"Employee".equals(role))
            throw new IllegalArgumentException("Select a valid role.");
    }

    private boolean blank(String value) { return value == null || value.isBlank(); }
}

package com.mycompany.myostockmanagement.service;

import com.mycompany.myostockmanagement.dao.AuthDAO;
import java.sql.SQLException;

/** Validates the login request and delegates account verification. */
public class AuthService {
    private final AuthDAO dao = new AuthDAO();
    public AuthDAO.AuthUser authenticate(String employeeId, String password) throws SQLException {
        if (employeeId == null || employeeId.isBlank() || password == null || password.isBlank())
            throw new IllegalArgumentException("Enter your Employee ID and password.");
        return dao.authenticate(employeeId.trim(), password);
    }
}

package com.mycompany.myostockmanagement.gui;

/** Holds authenticated employee details for the current desktop session. */
public final class SessionContext {
    private static String employeeId;
    private static String fullName = "User";
    private static String role = "Employee";
    private SessionContext() {}
    public static void setSession(String id, String name, String userRole) {
        employeeId = id == null ? null : id.trim();
        fullName = name == null || name.isBlank() ? "User" : name;
        role = userRole == null || userRole.isBlank() ? "Employee" : userRole;
    }
    public static String getEmployeeId() { return employeeId; }
    public static String getFullName() { return fullName; }
    public static String getRole() { return role; }
    public static void clear() { employeeId = null; fullName = "User"; role = "Employee"; }
}

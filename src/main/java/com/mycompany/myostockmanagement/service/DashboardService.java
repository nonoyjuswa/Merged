package com.mycompany.myostockmanagement.service;

import com.mycompany.myostockmanagement.dao.DashboardDAO;
import com.mycompany.myostockmanagement.dao.InventoryDAO;
import com.mycompany.myostockmanagement.dao.StockMovementDAO;
import java.sql.SQLException;
import java.util.List;

/** Coordinates dashboard, stock-by-rack and ledger queries for the UI. */
public class DashboardService {
    private final DashboardDAO dashboardDAO = new DashboardDAO();
    private final InventoryDAO inventoryDAO = new InventoryDAO();
    private final StockMovementDAO movementDAO = new StockMovementDAO();

    public List<Object[]> restockingProducts() throws SQLException { return dashboardDAO.findRestockingProducts(); }
    public List<Object[]> stockByRack() throws SQLException { return inventoryDAO.findAll(); }
    public Object[][] latestMovements(int limit) throws SQLException {
        if (limit < 1 || limit > 1000) throw new IllegalArgumentException("Movement limit must be from 1 to 1000.");
        return movementDAO.findLatest(limit);
    }
}

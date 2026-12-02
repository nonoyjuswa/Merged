package com.mycompany.myostockmanagement.service;

import com.mycompany.myostockmanagement.dao.ReportsDAO;
import com.mycompany.myostockmanagement.model.ReportResult;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

/** Report catalog and business-facing entry point for the Reports UI. */
public class ReportsService {
    private final ReportsDAO dao = new ReportsDAO();
    private static final Map<String, String> REPORTS = new LinkedHashMap<>();
    static {
        REPORTS.put("products", "Products Registry");
        REPORTS.put("suppliers", "Supplier Registry");
        REPORTS.put("employees", "Employee Registry");
        REPORTS.put("receiving", "Goods Receiving");
        REPORTS.put("issuance", "Stock Issuance");
        REPORTS.put("adjustment", "Stock Adjustment");
        REPORTS.put("transfer", "Stock Transfer");
        REPORTS.put("onhand", "Stock-on-Hand Summary");
        REPORTS.put("ledger", "Stock Movement Ledger");
    }
    public Map<String, String> reportCatalog() { return Map.copyOf(REPORTS); }
    public ReportResult generate(String key) throws SQLException {
        if (key == null || !REPORTS.containsKey(key)) throw new IllegalArgumentException("Select a valid report.");
        return dao.generate(key);
    }
}

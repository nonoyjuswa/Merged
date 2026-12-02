package com.mycompany.myostockmanagement.service;

import com.mycompany.myostockmanagement.dao.StockIssuanceDAO;
import com.mycompany.myostockmanagement.model.IssuanceItem;
import com.mycompany.myostockmanagement.model.StockIssuanceModel;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

public class StockIssuanceService {
    private final StockIssuanceDAO dao = new StockIssuanceDAO();
    public List<StockIssuanceDAO.ProductOption> products() throws SQLException { return dao.findProducts(); }
    public String nextReference() throws SQLException { return dao.nextReference(); }
    public void post(String reference, LocalDate date, String issuedTo, String purpose, String employeeId, List<IssuanceItem> items) throws SQLException {
        if(blank(reference)||blank(issuedTo)||blank(purpose)) throw new IllegalArgumentException("Issuance number, Issued To and Purpose are required.");
        if(items==null||items.isEmpty()) throw new IllegalArgumentException("Add at least one item before posting.");
        if(date==null) throw new IllegalArgumentException("Issuance date is required.");
        if(blank(employeeId)) throw new IllegalArgumentException("A signed-in employee is required to issue stock.");
        Set<Integer> productIds = new HashSet<>();
        for (IssuanceItem item : items) {
            if (item == null || item.productId() <= 0) throw new IllegalArgumentException("Select a valid registered product for every issuance line.");
            if (item.issueQty() <= 0) throw new IllegalArgumentException("Every issue quantity must be greater than zero.");
            if (!productIds.add(item.productId())) throw new IllegalArgumentException("A product can only appear once in an issuance.");
            if (item.issueQty() > item.availableQty()) throw new IllegalArgumentException("Issue quantity exceeds the displayed available stock for " + item.productName() + ".");
        }
        int userId=dao.findUserId(employeeId);
        dao.post(new StockIssuanceModel(reference.trim(),date,issuedTo.trim(),purpose.trim(),userId,List.copyOf(items)));
    }
    private boolean blank(String s){return s==null||s.isBlank();}
}

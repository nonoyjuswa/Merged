package com.mycompany.myostockmanagement.service;

import com.mycompany.myostockmanagement.dao.ReceivingDAO;
import com.mycompany.myostockmanagement.dao.RackDAO;
import com.mycompany.myostockmanagement.dao.ProductRegistryDAO;
import com.mycompany.myostockmanagement.dao.SupplierDAO;
import com.mycompany.myostockmanagement.model.ProductRegistryModel;
import com.mycompany.myostockmanagement.model.Supplier;
import com.mycompany.myostockmanagement.model.ReceivingItemModel;
import com.mycompany.myostockmanagement.model.ReceivingModel;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReceivingService {
    private final ReceivingDAO dao = new ReceivingDAO();
    private final RackDAO rackDAO = new RackDAO();
    private final ProductRegistryDAO productDAO = new ProductRegistryDAO();
    private final SupplierDAO supplierDAO = new SupplierDAO();

    public List<Supplier> searchSuppliers(String query) throws SQLException { return supplierDAO.search(query); }
    public List<RackDAO.Rack> activeRacks() throws SQLException { return rackDAO.findActive(); }
    public List<ProductRegistryModel> searchProducts(String query) throws SQLException { return productDAO.search(query); }

    public boolean saveReceiving(ReceivingModel receiving, List<ReceivingItemModel> items) throws SQLException {
        if (receiving == null) throw new IllegalArgumentException("Receiving information is required.");
        require(receiving.getReferenceNo(), "Receipt number is required.");
        require(receiving.getSupplier(), "Select a supplier.");
        if (receiving.getSupplierId() <= 0) throw new IllegalArgumentException("Select a supplier from the Supplier Registry.");
        require(receiving.getDeliveryReference(), "Delivery reference is required.");
        if (receiving.getRackId() <= 0) throw new IllegalArgumentException("Select a valid destination rack.");
        if (receiving.getReceivedBy() <= 0) throw new IllegalArgumentException("A signed-in employee is required.");
        try { LocalDate.parse(receiving.getDeliveryDate()); }
        catch (RuntimeException ex) { throw new IllegalArgumentException("Delivery date must use YYYY-MM-DD."); }
        if (!"Draft".equals(receiving.getStatus()) && !"Pending Review".equals(receiving.getStatus()))
            throw new IllegalArgumentException("New receipts can only be saved as Draft or Pending Review.");
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("Add at least one received item.");
        Set<Integer> productIds = new HashSet<>();
        for (ReceivingItemModel item : items) {
            if (item == null || item.getProductId() <= 0) throw new IllegalArgumentException("Every item must be a valid registered product.");
            if (!productIds.add(item.getProductId())) throw new IllegalArgumentException("A product can only appear once per receipt. Edit its existing row instead.");
            if (item.getDeliveredQty() <= 0) throw new IllegalArgumentException("Delivered quantity must be greater than zero.");
            if (item.getAcceptedQty() < 0 || item.getRejectedQty() < 0) throw new IllegalArgumentException("Accepted and rejected quantities cannot be negative.");
            if (item.getAcceptedQty() + item.getRejectedQty() != item.getDeliveredQty())
                throw new IllegalArgumentException("For each item, accepted quantity plus rejected quantity must equal delivered quantity.");
        }
        return dao.saveReceiving(receiving, items);
    }

    public int findUserIdByEmployeeId(String employeeId) throws SQLException {
        if (employeeId == null || employeeId.isBlank()) throw new IllegalArgumentException("Please sign in again before receiving stock.");
        return dao.findUserIdByEmployeeId(employeeId.trim());
    }
    public List<ReceivingModel> getAllReceiving() throws SQLException { return dao.getAllReceiving(); }
    public ReceivingModel getReceivingById(int id) throws SQLException { checkId(id); return dao.getReceivingById(id); }
    public List<ReceivingItemModel> getReceivingItems(int id) throws SQLException { checkId(id); return dao.getReceivingItems(id); }
    public String getRackName(int id) throws SQLException { checkId(id); return dao.getRackName(id); }
    public String getEmployeeName(int id) throws SQLException { checkId(id); return dao.getEmployeeName(id); }
    public boolean submitReceiving(int id) throws SQLException { checkId(id); return dao.submitReceiving(id); }
    public boolean approveReceiving(int id) throws SQLException { checkId(id); return dao.approveReceiving(id); }
    public boolean rejectReceiving(int id, String note) throws SQLException { checkId(id); require(note, "A rejection note is required."); return dao.rejectReceiving(id, note.trim()); }
    public boolean postReceiving(int id) throws SQLException { checkId(id); return dao.postReceiving(id); }

    private void checkId(int id) { if (id <= 0) throw new IllegalArgumentException("Select a valid receiving record."); }
    private void require(String value, String message) { if (value == null || value.isBlank()) throw new IllegalArgumentException(message); }
}

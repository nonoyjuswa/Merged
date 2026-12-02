package com.mycompany.myostockmanagement.dao;

import com.mycompany.myostockmanagement.db.DBConnection;
import com.mycompany.myostockmanagement.model.StockTransferLine;
import java.sql.*;
import java.util.*;

/** All SQL for stock transfer screens is centralized here. */
public class StockTransferDAO {
    public List<Object[]> findRows(String status) throws SQLException {
        String sql="SELECT st.transfer_no,st.transfer_date,ws.warehouse_name source_warehouse,wd.warehouse_name destination_warehouse,COUNT(DISTINCT sti.product_id) total_products,st.requested_by,st.approved_by,st.status,st.remarks FROM stock_transfers st LEFT JOIN warehouses ws ON ws.warehouse_id=st.source_warehouse_id LEFT JOIN warehouses wd ON wd.warehouse_id=st.destination_warehouse_id LEFT JOIN stock_transfer_items sti ON sti.transfer_id=st.transfer_id WHERE (?='ALL' OR st.status=?) GROUP BY st.transfer_id ORDER BY st.transfer_date DESC,st.transfer_id DESC";
        List<Object[]> rows=new ArrayList<>();
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setString(1,status);p.setString(2,status);try(ResultSet r=p.executeQuery()){while(r.next())rows.add(new Object[]{r.getString("transfer_no"),r.getTimestamp("transfer_date"),r.getString("source_warehouse"),r.getString("destination_warehouse"),r.getInt("total_products"),r.getString("requested_by"),r.getString("approved_by"),r.getString("status"),r.getString("remarks")});}}
        return rows;
    }
    public String nextTransferNo() throws SQLException {
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT COALESCE(MAX(CAST(SUBSTRING(transfer_no,5) AS UNSIGNED)),0)+1 FROM stock_transfers");ResultSet r=p.executeQuery()){r.next();return String.format("TRF-%03d",r.getInt(1));}
    }
    public List<String> warehouses() throws SQLException {
        List<String> rows=new ArrayList<>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT warehouse_name FROM warehouses WHERE status='ACTIVE' ORDER BY warehouse_name");ResultSet r=p.executeQuery()){while(r.next())rows.add(r.getString(1));}return rows;
    }
    public List<Object[]> products(String q) throws SQLException {
        List<Object[]> rows=new ArrayList<>();String sql="SELECT product_id,product_code,product_name,quantity,unit_price AS unit_cost FROM products WHERE product_code LIKE ? OR product_name LIKE ? ORDER BY product_name";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){String x="%"+(q==null?"":q.trim())+"%";p.setString(1,x);p.setString(2,x);try(ResultSet r=p.executeQuery()){while(r.next())rows.add(new Object[]{r.getInt(1),r.getString(2),r.getString(3),r.getInt(4),r.getBigDecimal(5)});}}return rows;
    }
    public Map<String,Object> draftHeader(String transferNo) throws SQLException {
        String sql="SELECT st.transfer_no,st.transfer_date,st.requested_by,st.remarks,ws.warehouse_name source_warehouse,wd.warehouse_name destination_warehouse FROM stock_transfers st JOIN warehouses ws ON ws.warehouse_id=st.source_warehouse_id JOIN warehouses wd ON wd.warehouse_id=st.destination_warehouse_id WHERE st.transfer_no=? AND st.status='DRAFT'";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setString(1,transferNo);try(ResultSet r=p.executeQuery()){if(!r.next())throw new SQLException("Draft not found: "+transferNo);Map<String,Object> m=new HashMap<>();m.put("transfer_date",r.getTimestamp("transfer_date"));m.put("requested_by",r.getString("requested_by"));m.put("remarks",r.getString("remarks"));m.put("source_warehouse",r.getString("source_warehouse"));m.put("destination_warehouse",r.getString("destination_warehouse"));return m;}}
    }
    public List<Object[]> draftItems(String transferNo) throws SQLException {
        String sql="SELECT p.product_id,p.product_code,p.product_name,p.quantity available_stock,sti.quantity,sti.unit_cost,sti.subtotal FROM stock_transfer_items sti JOIN products p ON p.product_id=sti.product_id JOIN stock_transfers st ON st.transfer_id=sti.transfer_id WHERE st.transfer_no=? AND st.status='DRAFT'";
        List<Object[]> rows=new ArrayList<>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setString(1,transferNo);try(ResultSet r=p.executeQuery()){while(r.next())rows.add(new Object[]{r.getInt("product_id"),r.getString("product_code"),r.getString("product_name"),r.getInt("available_stock"),r.getInt("quantity"),r.getBigDecimal("unit_cost"),r.getBigDecimal("subtotal")});}}return rows;
    }
    public void saveDraft(String transferNo,Timestamp transferDate,String source,String destination,String requestedBy,String remarks,List<StockTransferLine> lines) throws SQLException {
        try(Connection c=DBConnection.getConnection()) {c.setAutoCommit(false);try{
            if(source.equals(destination))throw new SQLException("Source and destination warehouses cannot be the same.");
            int sourceId=warehouseId(c,source),destId=warehouseId(c,destination);Integer transferId=null;
            try(PreparedStatement p=c.prepareStatement("SELECT transfer_id FROM stock_transfers WHERE transfer_no=? AND status='DRAFT' FOR UPDATE")){p.setString(1,transferNo);try(ResultSet r=p.executeQuery()){if(r.next())transferId=r.getInt(1);}}
            if(transferId==null){try(PreparedStatement p=c.prepareStatement("INSERT INTO stock_transfers(transfer_no,source_warehouse_id,destination_warehouse_id,transfer_date,requested_by,status,remarks,total_products) VALUES(?,?,?,?,?,'DRAFT',?,?)",Statement.RETURN_GENERATED_KEYS)){p.setString(1,transferNo);p.setInt(2,sourceId);p.setInt(3,destId);p.setTimestamp(4,transferDate);p.setString(5,requestedBy);p.setString(6,remarks);p.setInt(7,lines.size());p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){r.next();transferId=r.getInt(1);}}}
            else {try(PreparedStatement p=c.prepareStatement("UPDATE stock_transfers SET source_warehouse_id=?,destination_warehouse_id=?,transfer_date=?,requested_by=?,remarks=?,total_products=? WHERE transfer_id=? AND status='DRAFT'")){p.setInt(1,sourceId);p.setInt(2,destId);p.setTimestamp(3,transferDate);p.setString(4,requestedBy);p.setString(5,remarks);p.setInt(6,lines.size());p.setInt(7,transferId);if(p.executeUpdate()!=1)throw new SQLException("Draft is no longer editable.");}try(PreparedStatement p=c.prepareStatement("DELETE FROM stock_transfer_items WHERE transfer_id=?")){p.setInt(1,transferId);p.executeUpdate();}}
            Set<Integer> seen=new HashSet<>();
            try(PreparedStatement stock=c.prepareStatement("SELECT quantity FROM products WHERE product_id=? FOR UPDATE");PreparedStatement item=c.prepareStatement("INSERT INTO stock_transfer_items(transfer_id,product_id,quantity,received_quantity,unit_cost,subtotal) VALUES(?,?,?,0,?,?)")){
                for(StockTransferLine line:lines){if(line.productId()<=0||line.quantity()<=0||!seen.add(line.productId()))throw new SQLException("Each product must appear once with a positive quantity.");stock.setInt(1,line.productId());try(ResultSet r=stock.executeQuery()){if(!r.next())throw new SQLException("Product not found: "+line.productId());int available=r.getInt(1);if(line.quantity()>available)throw new SQLException("Insufficient stock for product ID "+line.productId()+". Available: "+available);}
                    item.setInt(1,transferId);item.setInt(2,line.productId());item.setInt(3,line.quantity());item.setBigDecimal(4,line.unitCost());item.setBigDecimal(5,line.subtotal());item.addBatch();}
                item.executeBatch();
            }
            c.commit();
        }catch(SQLException|RuntimeException e){c.rollback();throw e;}finally{c.setAutoCommit(true);}}
    }
    public void submit(String transferNo)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE stock_transfers SET status='PENDING' WHERE transfer_no=? AND status='DRAFT'")){p.setString(1,transferNo);if(p.executeUpdate()!=1)throw new SQLException("Draft not found or already submitted.");}}
    public void updateStatus(String transferNo,String oldStatus,String newStatus)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE stock_transfers SET status=? WHERE transfer_no=? AND status=?")){p.setString(1,newStatus);p.setString(2,transferNo);p.setString(3,oldStatus);if(p.executeUpdate()!=1)throw new SQLException("Transfer status changed. Refresh and try again.");}}
    public void delete(String transferNo)throws SQLException{try(Connection c=DBConnection.getConnection()){c.setAutoCommit(false);try{int id;try(PreparedStatement p=c.prepareStatement("SELECT transfer_id FROM stock_transfers WHERE transfer_no=? FOR UPDATE")){p.setString(1,transferNo);try(ResultSet r=p.executeQuery()){if(!r.next())throw new SQLException("Transfer record not found.");id=r.getInt(1);}}try(PreparedStatement p=c.prepareStatement("DELETE FROM stock_transfer_items WHERE transfer_id=?")){p.setInt(1,id);p.executeUpdate();}try(PreparedStatement p=c.prepareStatement("DELETE FROM stock_transfers WHERE transfer_id=?")){p.setInt(1,id);if(p.executeUpdate()!=1)throw new SQLException("Transfer could not be deleted.");}c.commit();}catch(SQLException e){c.rollback();throw e;}finally{c.setAutoCommit(true);}}}
    public String reportText(String transferNo) throws SQLException {
        StringBuilder b=new StringBuilder("JMMS HARDWARE\nSTOCK TRANSFER REPORT\n============================================\n\n");
        String h="SELECT st.transfer_no,st.transfer_date,ws.warehouse_name source_warehouse,wd.warehouse_name destination_warehouse,st.requested_by,st.approved_by,st.status,st.remarks FROM stock_transfers st JOIN warehouses ws ON ws.warehouse_id=st.source_warehouse_id JOIN warehouses wd ON wd.warehouse_id=st.destination_warehouse_id WHERE st.transfer_no=?";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(h)){p.setString(1,transferNo);try(ResultSet r=p.executeQuery()){if(!r.next())throw new SQLException("Transfer record not found: "+transferNo);b.append("Transfer No.: ").append(r.getString("transfer_no")).append('\n').append("Transfer Date: ").append(r.getTimestamp("transfer_date")).append('\n').append("Source Warehouse: ").append(r.getString("source_warehouse")).append('\n').append("Destination Warehouse: ").append(r.getString("destination_warehouse")).append('\n').append("Requested By: ").append(r.getString("requested_by")).append('\n').append("Approved By: ").append(r.getString("approved_by")).append('\n').append("Status: ").append(r.getString("status")).append('\n').append("Remarks: ").append(r.getString("remarks")).append("\n\n");}}
        b.append("TRANSFERRED PRODUCTS\n--------------------------------------------------\n").append(String.format("%-15s %-20s %8s %10s %12s%n","Product Code","Product Name","Quantity","Unit Cost","Subtotal"));
        String q="SELECT p.product_code,p.product_name,sti.quantity,sti.unit_cost,sti.subtotal FROM stock_transfer_items sti JOIN stock_transfers st ON st.transfer_id=sti.transfer_id JOIN products p ON p.product_id=sti.product_id WHERE st.transfer_no=?";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setString(1,transferNo);try(ResultSet r=p.executeQuery()){while(r.next())b.append(String.format("%-15s %-20s %8d %10.2f %12.2f%n",r.getString("product_code"),r.getString("product_name"),r.getInt("quantity"),r.getBigDecimal("unit_cost"),r.getBigDecimal("subtotal")));}}
        b.append("\n============================================\nEND OF STOCK TRANSFER REPORT\n");return b.toString();
    }
    private int warehouseId(Connection c,String name)throws SQLException{try(PreparedStatement p=c.prepareStatement("SELECT warehouse_id FROM warehouses WHERE warehouse_name=? AND status='ACTIVE'")){p.setString(1,name);try(ResultSet r=p.executeQuery()){if(r.next())return r.getInt(1);}}throw new SQLException("Active warehouse not found: "+name);}
}

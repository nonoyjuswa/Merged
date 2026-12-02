/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.myostockmanagement.gui;
import com.mycompany.myostockmanagement.service.StockTransferService;
import com.mycompany.myostockmanagement.model.StockTransferLine;
import java.sql.SQLException;
import java.sql.Timestamp;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 *
 * @author acer
 */
public class CreateStockTransfer extends javax.swing.JFrame {
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CreateStockTransfer.class.getName());
    private final StockTransferService transferService = new StockTransferService();

    /**
     * Creates new form CreateStockTransfer
     */
private StockTransfer stockTransferWindow;
public CreateStockTransfer(StockTransfer window,String transferNo) {
    initComponents();
    NavigationHelper.wireDashboardAndProducts(this, btndashboard, btnPRODUCTS1);
    NavigationHelper.wireSessionAndClock(this, lblUsername, lbldate, clock);
    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

    this.stockTransferWindow = window;

        setupTransferProductTable();
        try {
            java.util.List<String> warehouses=transferService.warehouses();
            cmbSourceWarehouse.removeAllItems(); cmbDestinationWarehouse.removeAllItems();
            for(String warehouse:warehouses){cmbSourceWarehouse.addItem(warehouse);cmbDestinationWarehouse.addItem(warehouse);}
        } catch(SQLException ex){JOptionPane.showMessageDialog(this,"Unable to load warehouses: "+ex.getMessage());}

    if (transferNo == null) {
        generateTransferNo();
        setTransferDate();
    } else {
        txtTransferNo.setText(transferNo);
        loadDraftDetails(transferNo);
    }
    

    txtTransferNo.setEditable(false);
    txtTransferNo.setFocusable(false);

    GrandTotal.setText("₱ 0.00");
      
}
public CreateStockTransfer() {
    this(null, null);
}
private void loadDraftDetails(String transferNo) {
        try {
            java.util.Map<String,Object> h=transferService.draftHeader(transferNo);
            cmbSourceWarehouse.setSelectedItem(h.get("source_warehouse")); cmbDestinationWarehouse.setSelectedItem(h.get("destination_warehouse"));
            txtRequestedBy.setText(String.valueOf(h.get("requested_by"))); txtRemarks.setText(h.get("remarks")==null?"":String.valueOf(h.get("remarks")));
            dateTransfer.setText(String.valueOf(h.get("transfer_date")));
            DefaultTableModel model=(DefaultTableModel)tblTransferProducts.getModel(); model.setRowCount(0);
            for(Object[] row:transferService.draftItems(transferNo)) model.addRow(row);
            calculateGrandTotal();
        } catch(SQLException ex) { JOptionPane.showMessageDialog(this,"Error loading draft details: "+ex.getMessage(),"Database Error",JOptionPane.ERROR_MESSAGE); }
    
    }
    
    private void setupTransferProductTable() {

    DefaultTableModel model = new DefaultTableModel(
        new Object[]{
            "Product ID",
            "Product Code",
            "Product Name",
            "Available Stock",
            "Transfer Quantity",
            "Unit Cost",
            "Total Cost"
        }, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblTransferProducts.setModel(model);

    // Hide Product ID column
    tblTransferProducts.removeColumn(
        tblTransferProducts.getColumnModel().getColumn(0)
    );
}
    
  
private void calculateGrandTotal() {
    DefaultTableModel model =
            (DefaultTableModel) tblTransferProducts.getModel();

    BigDecimal grandTotal = BigDecimal.ZERO;

    for (int i = 0; i < model.getRowCount(); i++) {
        Object value = model.getValueAt(i, 6);

        if (value != null && !value.toString().trim().isEmpty()) {
            grandTotal = grandTotal.add(
                    new BigDecimal(value.toString())
            );
        }
    }

    GrandTotal.setText("₱ " +
            grandTotal.setScale(2, RoundingMode.HALF_UP).toPlainString());
}
private void generateTransferNo() {
        try { txtTransferNo.setText(transferService.nextTransferNo()); }
        catch(SQLException ex){JOptionPane.showMessageDialog(this,"Error generating transfer number: "+ex.getMessage());}
    
    }
    private void setTransferDate() {
    java.text.SimpleDateFormat sdf =
        new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    dateTransfer.setText(sdf.format(new java.util.Date()));
    dateTransfer.setEditable(false);
    dateTransfer.setFocusable(false);
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jButton7 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        txtTransferNo = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        dateTransfer = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        cmbSourceWarehouse = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        cmbDestinationWarehouse = new javax.swing.JComboBox<>();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txtRequestedBy = new javax.swing.JTextField();
        txtRemarks = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTransferProducts = new javax.swing.JTable();
        jButton9 = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        GrandTotal = new javax.swing.JLabel();
        SaveDraft = new javax.swing.JButton();
        Save = new javax.swing.JButton();
        Remove = new javax.swing.JButton();
        sidebarPanel = new javax.swing.JPanel();
        btndashboard = new javax.swing.JButton();
        btnPRODUCTS1 = new javax.swing.JButton();
        btnSUPPLIERS1 = new javax.swing.JButton();
        btnREPORTS1 = new javax.swing.JButton();
        btnusers = new javax.swing.JButton();
        btnSignout = new javax.swing.JButton();
        lblTitle1 = new javax.swing.JLabel();
        datetimePanel = new javax.swing.JPanel();
        lblClock = new javax.swing.JLabel();
        lblDateTimeTitle = new javax.swing.JLabel();
        lbldate = new javax.swing.JLabel();
        clock = new javax.swing.JLabel();
        lblSignedinas = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        btnstockdjustment = new javax.swing.JButton();
        btngoodsreceiving = new javax.swing.JButton();
        btnstockissuance = new javax.swing.JButton();
        btnastocktransfer = new javax.swing.JButton();
        lblSubtitle1 = new javax.swing.JLabel();
        lblSubtitle3 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        tblmovements = new javax.swing.JTable();
        lblSubtitle4 = new javax.swing.JLabel();
        lblSubtitle5 = new javax.swing.JLabel();
        lblSubtitle6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("NEW TRANSFER");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("Correct the system quality when a physical count differs, or when stock must be written off for a documented reason.");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("Transactions ");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel10.setText("/");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        jLabel11.setText("Stock Transfer");

        jButton7.setText("Back");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jLabel12.setText("Transfer No.");

        txtTransferNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTransferNoActionPerformed(evt);
            }
        });

        jLabel13.setText("Transfer Date.");

        dateTransfer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dateTransferActionPerformed(evt);
            }
        });

        jLabel14.setText("Source");

        cmbSourceWarehouse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Main Warehouse", "Branch Warehouse 1", "Branch Warehouse 2" }));

        jLabel15.setText("Destination");

        cmbDestinationWarehouse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Main Warehouse", "Branch Warehouse 1", "Branch Warehouse 2" }));

        jLabel16.setText("Requested By");

        jLabel17.setText("Remarks");

        txtRequestedBy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRequestedByActionPerformed(evt);
            }
        });

        txtRemarks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRemarksActionPerformed(evt);
            }
        });

        jLabel18.setText("Products");

        tblTransferProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Product Code", "Product Name", "Quantity", "Unit cost", "Total Cost"
            }
        ));
        tblTransferProducts.setPreferredSize(new java.awt.Dimension(300, 50));
        jScrollPane1.setViewportView(tblTransferProducts);

        jButton9.setText("+ Add Product");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel19.setText("Grand Total");

        GrandTotal.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        GrandTotal.setForeground(new java.awt.Color(0, 153, 0));

        SaveDraft.setBackground(new java.awt.Color(153, 255, 255));
        SaveDraft.setText("Draft");
        SaveDraft.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveDraftActionPerformed(evt);
            }
        });

        Save.setBackground(new java.awt.Color(0, 51, 255));
        Save.setText("Save");
        Save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveActionPerformed(evt);
            }
        });

        Remove.setText("Remove Product");
        Remove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RemoveActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(txtTransferNo, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14)
                            .addComponent(cmbSourceWarehouse, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16)
                            .addComponent(txtRequestedBy, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel15)
                                    .addComponent(dateTransfer, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel13))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtRemarks, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel17)
                                    .addComponent(cmbDestinationWarehouse, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel18)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel19)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(Remove)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(GrandTotal))
                            .addComponent(jButton9)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(SaveDraft)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Save)
                        .addGap(15, 15, 15))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTransferNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dateTransfer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jLabel15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbSourceWarehouse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbDestinationWarehouse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(jLabel17))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRequestedBy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtRemarks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton9)
                    .addComponent(Remove))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(GrandTotal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveDraft)
                    .addComponent(Save))
                .addGap(129, 129, 129))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 678, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(182, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 629, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jButton7))))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel11)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jButton7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(64, Short.MAX_VALUE))
        );

        sidebarPanel.setBackground(new java.awt.Color(51, 153, 255));
        sidebarPanel.setMinimumSize(new java.awt.Dimension(250, 0));

        btndashboard.setText("DASHBOARD");
        btndashboard.setFocusPainted(false);
        btndashboard.setMargin(new java.awt.Insets(5, 12, 5, 5));
        btndashboard.setPreferredSize(new java.awt.Dimension(220, 40));

        btnPRODUCTS1.setText("PRODUCTS");

        btnSUPPLIERS1.setText("SUPPLIERS");
        btnSUPPLIERS1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSUPPLIERS1ActionPerformed(evt);
            }
        });

        btnREPORTS1.setText("REPORTS");
        btnREPORTS1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnREPORTS1ActionPerformed(evt);
            }
        });

        btnusers.setText("USERS");
        btnusers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnusersActionPerformed(evt);
            }
        });

        btnSignout.setText("SIGN OUT");
        btnSignout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSignoutActionPerformed(evt);
            }
        });

        lblTitle1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle1.setText("JMMS_Hardware");
        lblTitle1.setPreferredSize(new java.awt.Dimension(250, 32));

        datetimePanel.setPreferredSize(new java.awt.Dimension(230, 125));

        lblDateTimeTitle.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDateTimeTitle.setText("Date and Time:");

        lbldate.setText("date");

        clock.setText("time");

        javax.swing.GroupLayout datetimePanelLayout = new javax.swing.GroupLayout(datetimePanel);
        datetimePanel.setLayout(datetimePanelLayout);
        datetimePanelLayout.setHorizontalGroup(
            datetimePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(datetimePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(datetimePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblClock)
                    .addComponent(lblDateTimeTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clock, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(lbldate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        datetimePanelLayout.setVerticalGroup(
            datetimePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(datetimePanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblDateTimeTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbldate, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clock, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(72, 72, 72)
                .addComponent(lblClock))
        );

        lblSignedinas.setText("Signed In As:");

        lblUsername.setText("name");

        btnstockdjustment.setText("STOCK ADJUSTMENT");
        btnstockdjustment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnstockdjustmentActionPerformed(evt);
            }
        });

        btngoodsreceiving.setText("GOODS RECEIVING");
        btngoodsreceiving.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btngoodsreceivingActionPerformed(evt);
            }
        });

        btnstockissuance.setText("STOCK ISSUANCE");
        btnstockissuance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnstockissuanceActionPerformed(evt);
            }
        });

        btnastocktransfer.setText("STOCK TRANSFER");
        btnastocktransfer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnastocktransferActionPerformed(evt);
            }
        });

        lblSubtitle1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle1.setText("Overview");

        lblSubtitle3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle3.setText("Registry");

        tblmovements.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Date", "Time", "StockMovement", "Product", "QTY", "Rack", "Employee"
            }
        ));
        jScrollPane8.setViewportView(tblmovements);

        lblSubtitle4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle4.setText("Admins");

        lblSubtitle5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle5.setText("Reports");

        lblSubtitle6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle6.setText("Inventory");

        javax.swing.GroupLayout sidebarPanelLayout = new javax.swing.GroupLayout(sidebarPanel);
        sidebarPanel.setLayout(sidebarPanelLayout);
        sidebarPanelLayout.setHorizontalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSubtitle1)
                    .addComponent(lblSubtitle3)
                    .addGroup(sidebarPanelLayout.createSequentialGroup()
                        .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(datetimePanel, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                .addComponent(btnusers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnastocktransfer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnstockdjustment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnREPORTS1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSUPPLIERS1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnPRODUCTS1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btndashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnstockissuance, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btngoodsreceiving, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(btnSignout, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblSignedinas, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblSubtitle4)
                            .addComponent(lblSubtitle5)
                            .addComponent(lblSubtitle6))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 601, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        sidebarPanelLayout.setVerticalGroup(
            sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanelLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btndashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle3)
                .addGroup(sidebarPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarPanelLayout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(btnPRODUCTS1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSUPPLIERS1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblSubtitle6)
                        .addGap(4, 4, 4)
                        .addComponent(btngoodsreceiving, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnstockissuance, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnastocktransfer, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnstockdjustment, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSubtitle5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnREPORTS1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSubtitle4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnusers, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(datetimePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSignedinas)
                        .addGap(34, 34, 34)
                        .addComponent(lblUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)
                        .addComponent(btnSignout)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, sidebarPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane8)
                        .addGap(14, 14, 14))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTransferNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTransferNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTransferNoActionPerformed

    private void dateTransferActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateTransferActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateTransferActionPerformed

    private void txtRequestedByActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRequestedByActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRequestedByActionPerformed

    private void txtRemarksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRemarksActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRemarksActionPerformed

    private void SaveActionPerformed(java.awt.event.ActionEvent evt) {
        String transferNo=txtTransferNo.getText().trim();
        if(tblTransferProducts.getRowCount()==0){JOptionPane.showMessageDialog(this,"Please add at least one product.");return;}
        if(JOptionPane.showConfirmDialog(this,"Submit this stock transfer?","Confirm Transfer",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
        try {
            transferService.submit(transferNo);
            JOptionPane.showMessageDialog(this,"Stock transfer submitted successfully!\nTransfer No: "+transferNo+"\nStatus: PENDING");
            if(stockTransferWindow!=null){stockTransferWindow.loadDraftTransfers();stockTransferWindow.loadStockTransfers();}
            dispose();
        } catch(SQLException ex){JOptionPane.showMessageDialog(this,"Error submitting transfer: "+ex.getMessage(),"Submission Error",JOptionPane.ERROR_MESSAGE);}
    
    }//GEN-LAST:event_SaveActionPerformed

    private void SaveDraftActionPerformed(java.awt.event.ActionEvent evt) {
        String source=cmbSourceWarehouse.getSelectedItem()==null?"":cmbSourceWarehouse.getSelectedItem().toString();
        String destination=cmbDestinationWarehouse.getSelectedItem()==null?"":cmbDestinationWarehouse.getSelectedItem().toString();
        String requested=txtRequestedBy.getText().trim();
        if(tblTransferProducts.getRowCount()==0){JOptionPane.showMessageDialog(this,"Please add at least one product.");return;}
        DefaultTableModel model=(DefaultTableModel)tblTransferProducts.getModel();
        java.util.List<StockTransferLine> lines=new java.util.ArrayList<>();
        try {
            for(int i=0;i<model.getRowCount();i++){
                int productId=Integer.parseInt(model.getValueAt(i,0).toString());
                int qty=Integer.parseInt(model.getValueAt(i,4).toString());
                java.math.BigDecimal cost=new java.math.BigDecimal(model.getValueAt(i,5).toString());
                java.math.BigDecimal subtotal=new java.math.BigDecimal(model.getValueAt(i,6).toString());
                lines.add(new StockTransferLine(productId,qty,cost,subtotal));
            }
            Timestamp timestamp=Timestamp.valueOf(dateTransfer.getText().trim());
            transferService.saveDraft(txtTransferNo.getText().trim(),timestamp,source,destination,requested,txtRemarks.getText().trim(),lines);
            JOptionPane.showMessageDialog(this,"Transfer draft saved successfully!\nTransfer No: "+txtTransferNo.getText());
            if(stockTransferWindow!=null)stockTransferWindow.loadDraftTransfers();
            dispose();
        } catch(Exception ex){JOptionPane.showMessageDialog(this,"Error saving draft: "+ex.getMessage(),"Save Error",JOptionPane.ERROR_MESSAGE);}
    
    }//GEN-LAST:event_SaveDraftActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            java.util.List<Object[]> products=transferService.products("");
            DefaultTableModel productModel=new DefaultTableModel(new Object[]{"Product ID","Product Code","Product Name","Available Stock","Unit Cost"},0){@Override public boolean isCellEditable(int row,int col){return false;}};
            for(Object[] row:products) if(((Number)row[3]).intValue()>0) productModel.addRow(row);
            if(productModel.getRowCount()==0){JOptionPane.showMessageDialog(this,"No available products in inventory.");return;}
            JTable productTable=new JTable(productModel);productTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);productTable.removeColumn(productTable.getColumnModel().getColumn(0));
            JScrollPane pane=new JScrollPane(productTable);pane.setPreferredSize(new java.awt.Dimension(650,250));
            if(JOptionPane.showConfirmDialog(this,pane,"Select Product",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE)!=JOptionPane.OK_OPTION)return;
            int selected=productTable.getSelectedRow();if(selected<0){JOptionPane.showMessageDialog(this,"Please select a product.");return;}
            int row=productTable.convertRowIndexToModel(selected);int productId=((Number)productModel.getValueAt(row,0)).intValue();String code=String.valueOf(productModel.getValueAt(row,1));String name=String.valueOf(productModel.getValueAt(row,2));int available=((Number)productModel.getValueAt(row,3)).intValue();java.math.BigDecimal cost=(java.math.BigDecimal)productModel.getValueAt(row,4);
            String input=JOptionPane.showInputDialog(this,"Product: "+name+"\nAvailable Stock: "+available+"\n\nEnter transfer quantity:");if(input==null)return;
            int qty=Integer.parseInt(input.trim());if(qty<=0||qty>available)throw new IllegalArgumentException("Quantity must be positive and cannot exceed available stock: "+available);
            DefaultTableModel transfer=(DefaultTableModel)tblTransferProducts.getModel();for(int i=0;i<transfer.getRowCount();i++)if(((Number)transfer.getValueAt(i,0)).intValue()==productId)throw new IllegalArgumentException("This product is already added to the transfer.");
            java.math.BigDecimal total=cost.multiply(java.math.BigDecimal.valueOf(qty));transfer.addRow(new Object[]{productId,code,name,available,qty,cost,total});calculateGrandTotal();
        } catch(NumberFormatException ex){JOptionPane.showMessageDialog(this,"Enter a valid whole-number quantity.","Invalid Quantity",JOptionPane.WARNING_MESSAGE);}
        catch(SQLException|IllegalArgumentException ex){JOptionPane.showMessageDialog(this,ex.getMessage(),"Product Selection",JOptionPane.ERROR_MESSAGE);}
    
    }//GEN-LAST:event_jButton9ActionPerformed

    private void RemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RemoveActionPerformed
       int selectedRow = tblTransferProducts.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this,
            "Please select a product to remove.");
        return;
    }

    DefaultTableModel model =
        (DefaultTableModel) tblTransferProducts.getModel();

    model.removeRow(selectedRow);

    calculateGrandTotal();
    }//GEN-LAST:event_RemoveActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
    this.dispose();

    if (stockTransferWindow != null) {
        stockTransferWindow.setVisible(true);
        stockTransferWindow.loadDraftTransfers();
        stockTransferWindow.loadStockTransfers();
    }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void btnSUPPLIERS1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSUPPLIERS1ActionPerformed
        NavigationHelper.navigate(this, new SUPPLIERS());
    }//GEN-LAST:event_btnSUPPLIERS1ActionPerformed

    private void btnREPORTS1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnREPORTS1ActionPerformed
        NavigationHelper.navigate(this, new REPORTS());
    }//GEN-LAST:event_btnREPORTS1ActionPerformed

    private void btnusersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnusersActionPerformed
        NavigationHelper.navigate(this, new USERS());
    }//GEN-LAST:event_btnusersActionPerformed

    private void btnSignoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignoutActionPerformed
        NavigationHelper.signOut(this);
    }//GEN-LAST:event_btnSignoutActionPerformed

    private void btnstockdjustmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnstockdjustmentActionPerformed
        NavigationHelper.navigate(this, new StockAdjustmentFrame());
    }//GEN-LAST:event_btnstockdjustmentActionPerformed

    private void btngoodsreceivingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btngoodsreceivingActionPerformed
        NavigationHelper.navigate(this, new GoodsReceivingFrame());
    }//GEN-LAST:event_btngoodsreceivingActionPerformed

    private void btnstockissuanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnstockissuanceActionPerformed
        NavigationHelper.navigate(this, new StockIssuance());
    }//GEN-LAST:event_btnstockissuanceActionPerformed

    private void btnastocktransferActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnastocktransferActionPerformed
        NavigationHelper.navigate(this, new StockTransfer());
    }//GEN-LAST:event_btnastocktransferActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
       java.awt.EventQueue.invokeLater(() -> new CreateStockTransfer().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel GrandTotal;
    private javax.swing.JButton Remove;
    private javax.swing.JButton Save;
    private javax.swing.JButton SaveDraft;
    private javax.swing.JButton btnPRODUCTS1;
    private javax.swing.JButton btnREPORTS1;
    private javax.swing.JButton btnSUPPLIERS1;
    private javax.swing.JButton btnSignout;
    private javax.swing.JButton btnastocktransfer;
    private javax.swing.JButton btndashboard;
    private javax.swing.JButton btngoodsreceiving;
    private javax.swing.JButton btnstockdjustment;
    private javax.swing.JButton btnstockissuance;
    private javax.swing.JButton btnusers;
    private javax.swing.JLabel clock;
    private javax.swing.JComboBox<String> cmbDestinationWarehouse;
    private javax.swing.JComboBox<String> cmbSourceWarehouse;
    private javax.swing.JTextField dateTransfer;
    private javax.swing.JPanel datetimePanel;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblClock;
    private javax.swing.JLabel lblDateTimeTitle;
    private javax.swing.JLabel lblSignedinas;
    private javax.swing.JLabel lblSubtitle1;
    private javax.swing.JLabel lblSubtitle3;
    private javax.swing.JLabel lblSubtitle4;
    private javax.swing.JLabel lblSubtitle5;
    private javax.swing.JLabel lblSubtitle6;
    private javax.swing.JLabel lblTitle1;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lbldate;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JTable tblTransferProducts;
    private javax.swing.JTable tblmovements;
    private javax.swing.JTextField txtRemarks;
    private javax.swing.JTextField txtRequestedBy;
    private javax.swing.JTextField txtTransferNo;
    // End of variables declaration//GEN-END:variables
}

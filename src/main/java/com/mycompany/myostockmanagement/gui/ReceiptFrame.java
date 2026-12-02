/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.myostockmanagement.gui;

import com.mycompany.myostockmanagement.model.ReceivingItemModel;
import com.mycompany.myostockmanagement.model.ReceivingModel;
import com.mycompany.myostockmanagement.service.ReceivingService;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Kurty
 */
public class ReceiptFrame extends javax.swing.JFrame {

    private final ReceivingService receivingService = new ReceivingService();
    private int receivingId = -1;
    private String receiptStatus = "";

    /**
     * Creates new form ReceiptFrame
     */
    public ReceiptFrame() {
        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        NavigationHelper.wireSessionAndClock(this, lblUsername, lbldate, clock);
        wireReceiptActions();
    }

    public ReceiptFrame(int receivingId) {
        this();
        this.receivingId = receivingId;
        loadReceipt();
    }

    private void wireReceiptActions() {
        btnClose.addActionListener(e -> NavigationHelper.navigate(this, new GoodsReceivingFrame()));
        btnPrintReceipt.addActionListener(e -> performReceiptAction());
        btndashboard.addActionListener(e -> NavigationHelper.navigate(this, new MainFrame(SessionContext.getFullName(), SessionContext.getRole(), SessionContext.getEmployeeId())));
        btnPRODUCTS1.addActionListener(e -> NavigationHelper.navigate(this, new PRODUCTS()));
        btnSUPPLIERS1.addActionListener(e -> NavigationHelper.navigate(this, new SUPPLIERS()));
        btnREPORTS1.addActionListener(e -> NavigationHelper.navigate(this, new REPORTS()));
        btnusers.addActionListener(e -> NavigationHelper.navigate(this, new USERS()));
        btnSignout.addActionListener(e -> NavigationHelper.signOut(this));
        btnstockdjustment.addActionListener(e -> NavigationHelper.navigate(this, new StockAdjustmentFrame()));
        btngoodsreceiving.addActionListener(e -> NavigationHelper.navigate(this, new GoodsReceivingFrame()));
        btnstockissuance.addActionListener(e -> NavigationHelper.navigate(this, new StockIssuance()));
        btnastocktransfer.addActionListener(e -> NavigationHelper.navigate(this, new StockTransfer()));
    }

    private void loadReceipt() {
        try {
            ReceivingModel receipt = receivingService.getReceivingById(receivingId);
            if (receipt == null) throw new IllegalArgumentException("The selected receipt no longer exists.");
            receiptStatus = receipt.getStatus();
            txtReceiptNo.setText(receipt.getReferenceNo());
            txtSupplier.setText(receipt.getSupplier());
            txtDeliveryReference.setText(receipt.getDeliveryReference());
            txtDeliveryDate.setText(receipt.getDeliveryDate());
            txtDestination.setText(receivingService.getRackName(receipt.getRackId()));
            lblReceivedBy.setText("Received By: " + receivingService.getEmployeeName(receipt.getReceivedBy()));
            lblVerifiedBy.setText("Status: " + receiptStatus);
            lblDateReceived.setText("Date Received: " + receipt.getDeliveryDate());
            lblDateVerified.setText("Review / Posting: " + receiptStatus);
            DefaultTableModel model = new DefaultTableModel(new Object[]{"Product", "Delivered Qty", "Accepted Qty", "Rejected Qty", "Remarks"}, 0) {
                @Override public boolean isCellEditable(int row, int column) { return false; }
            };
            int delivered = 0, accepted = 0, rejected = 0;
            List<ReceivingItemModel> items = receivingService.getReceivingItems(receivingId);
            for (ReceivingItemModel item : items) {
                model.addRow(new Object[]{item.getProductName(), item.getDeliveredQty(), item.getAcceptedQty(), item.getRejectedQty(), item.getRemarks()});
                delivered += item.getDeliveredQty(); accepted += item.getAcceptedQty(); rejected += item.getRejectedQty();
            }
            jTable1.setModel(model);
            lblTotalDelivered.setText(String.valueOf(delivered));
            lblTotalAccepted.setText(String.valueOf(accepted));
            lblTotalRejected.setText(String.valueOf(rejected));
            if ("Pending Review".equals(receiptStatus)) btnPrintReceipt.setText("Approve & Post Stock");
            else if ("Approved".equals(receiptStatus)) btnPrintReceipt.setText("Post Stock");
            else if ("Draft".equals(receiptStatus)) btnPrintReceipt.setText("Submit for Review");
            else btnPrintReceipt.setText("Print Receipt");
            btnPrintReceipt.setEnabled(!"Rejected".equals(receiptStatus));
        } catch (SQLException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Unable to load receipt:\n" + ex.getMessage(), "Receipt Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void performReceiptAction() {
        if (receivingId <= 0) { JOptionPane.showMessageDialog(this, "Open a receipt from the Goods Receiving list first."); return; }
        try {
            if ("Draft".equals(receiptStatus)) {
                if (receivingService.submitReceiving(receivingId)) JOptionPane.showMessageDialog(this, "Receipt submitted for review.");
                else JOptionPane.showMessageDialog(this, "Only a Draft receipt can be submitted.");
                loadReceipt();
            } else if ("Pending Review".equals(receiptStatus)) {
                int answer = JOptionPane.showConfirmDialog(this, "Approve this receipt and add all accepted quantities to stock?", "Confirm Receiving", JOptionPane.YES_NO_OPTION);
                if (answer != JOptionPane.YES_OPTION) return;
                if (!receivingService.approveReceiving(receivingId)) throw new IllegalStateException("Receipt could not be approved. Refresh and check its status.");
                if (!receivingService.postReceiving(receivingId)) throw new IllegalStateException("Receipt was approved but stock posting did not complete. Retry using Post Stock.");
                JOptionPane.showMessageDialog(this, "Receipt posted successfully. Accepted quantities were added to rack inventory, product totals, and the stock ledger.");
                loadReceipt();
            } else if ("Approved".equals(receiptStatus)) {
                if (receivingService.postReceiving(receivingId)) { JOptionPane.showMessageDialog(this, "Stock posted successfully."); loadReceipt(); }
                else JOptionPane.showMessageDialog(this, "Stock could not be posted. Check that the receipt is still Approved.");
            } else if ("Posted".equals(receiptStatus)) {
                try { jTable1.print(); } catch (java.awt.print.PrinterException ex) { JOptionPane.showMessageDialog(this, "Unable to print: " + ex.getMessage()); }
            }
        } catch (SQLException | IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Receiving Workflow", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel6 = new javax.swing.JLabel();
        txtReceiptNo = new javax.swing.JTextField();
        txtSupplier = new javax.swing.JTextField();
        txtDeliveryReference = new javax.swing.JTextField();
        txtDeliveryDate = new javax.swing.JTextField();
        txtDestination = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        lblTotalDelivered = new javax.swing.JLabel();
        lblTotalAccepted = new javax.swing.JLabel();
        lblTotalRejected = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel11 = new javax.swing.JLabel();
        lblReceivedBy = new javax.swing.JLabel();
        lblVerifiedBy = new javax.swing.JLabel();
        lblDateReceived = new javax.swing.JLabel();
        lblDateVerified = new javax.swing.JLabel();
        btnPrintReceipt = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();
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

        jPanel1.setBackground(new java.awt.Color(245, 247, 250));
        jPanel1.setPreferredSize(new java.awt.Dimension(850, 700));

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(0, 51, 102));
        jLabel17.setText("HARDWARE STORE");

        jLabel18.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(0, 0, 102));
        jLabel18.setText("GOODS RECEIVING RECEIPT");

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel1.setText("RECEIPT NO.");

        jLabel2.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel2.setText("SUPPLIER:");

        jLabel3.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel3.setText("DESTINATION:");

        jLabel4.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel4.setText("DELIVERY DATE:");

        jLabel5.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel5.setText("DELIVERY REFERENCE:");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel6.setText("RECEIVED ITEMS");

        txtReceiptNo.setEditable(false);
        txtReceiptNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtReceiptNoActionPerformed(evt);
            }
        });

        txtSupplier.setEditable(false);

        txtDeliveryReference.setEditable(false);

        txtDeliveryDate.setEditable(false);

        txtDestination.setEditable(false);
        txtDestination.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDestinationActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Product", "Delivered Qty", "Accepted Qty", "Rejected Qty", "Remarks"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable1.setRowHeight(35);
        jTable1.setShowGrid(true);
        jScrollPane1.setViewportView(jTable1);

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel7.setText("QUANTITY SUMMARY");

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel8.setText("Total Delivered:");

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel9.setText("Total Accepted:");

        jLabel10.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel10.setText("Total Rejected:");

        lblTotalDelivered.setText("0");

        lblTotalAccepted.setText("0");

        lblTotalRejected.setText("0");

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jLabel11.setText("AUTHORIZED PERSONNEL");

        lblReceivedBy.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        lblReceivedBy.setText("Received By:");

        lblVerifiedBy.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        lblVerifiedBy.setText("Verified By:");

        lblDateReceived.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        lblDateReceived.setText("Date Received:");

        lblDateVerified.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        lblDateVerified.setText("Date Verified:");

        btnPrintReceipt.setText("Print Receipt");

        btnClose.setText("Close");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addComponent(jSeparator2)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(txtSupplier)
                    .addComponent(txtDestination, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(txtDeliveryReference)
                    .addComponent(txtDeliveryDate, javax.swing.GroupLayout.DEFAULT_SIZE, 278, Short.MAX_VALUE))
                .addGap(183, 183, 183))
            .addComponent(jSeparator3)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(lblTotalDelivered, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalAccepted, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(87, 87, 87)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalRejected, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46))
            .addComponent(jSeparator4)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel17))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel6))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(txtReceiptNo, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel7))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel11))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblReceivedBy)
                            .addComponent(lblVerifiedBy))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDateVerified)
                            .addComponent(lblDateReceived))))
                .addGap(344, 344, 344))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel18)
                        .addGap(267, 267, 267))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 807, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(btnPrintReceipt)
                        .addGap(18, 18, 18)
                        .addComponent(btnClose)
                        .addGap(34, 34, 34))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel17)
                .addGap(18, 18, 18)
                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtReceiptNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel4))
                .addGap(4, 4, 4)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDeliveryDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDeliveryReference, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDestination, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7)
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10)
                    .addComponent(lblTotalDelivered)
                    .addComponent(lblTotalAccepted)
                    .addComponent(lblTotalRejected))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11)
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblReceivedBy)
                    .addComponent(lblDateReceived))
                .addGap(43, 43, 43)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblVerifiedBy)
                    .addComponent(lblDateVerified))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrintReceipt)
                    .addComponent(btnClose))
                .addGap(17, 17, 17))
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 833, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtReceiptNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReceiptNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtReceiptNoActionPerformed

    private void txtDestinationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDestinationActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDestinationActionPerformed

    private void btnSUPPLIERS1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSUPPLIERS1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSUPPLIERS1ActionPerformed

    private void btnREPORTS1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnREPORTS1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnREPORTS1ActionPerformed

    private void btnusersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnusersActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnusersActionPerformed

    private void btnSignoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignoutActionPerformed

    }//GEN-LAST:event_btnSignoutActionPerformed

    private void btnstockdjustmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnstockdjustmentActionPerformed

    }//GEN-LAST:event_btnstockdjustmentActionPerformed

    private void btngoodsreceivingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btngoodsreceivingActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btngoodsreceivingActionPerformed

    private void btnstockissuanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnstockissuanceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnstockissuanceActionPerformed

    private void btnastocktransferActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnastocktransferActionPerformed
        // TODO add your handling code here:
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ReceiptFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReceiptFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReceiptFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReceiptFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReceiptFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnPRODUCTS1;
    private javax.swing.JButton btnPrintReceipt;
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
    private javax.swing.JPanel datetimePanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblClock;
    private javax.swing.JLabel lblDateReceived;
    private javax.swing.JLabel lblDateTimeTitle;
    private javax.swing.JLabel lblDateVerified;
    private javax.swing.JLabel lblReceivedBy;
    private javax.swing.JLabel lblSignedinas;
    private javax.swing.JLabel lblSubtitle1;
    private javax.swing.JLabel lblSubtitle3;
    private javax.swing.JLabel lblSubtitle4;
    private javax.swing.JLabel lblSubtitle5;
    private javax.swing.JLabel lblSubtitle6;
    private javax.swing.JLabel lblTitle1;
    private javax.swing.JLabel lblTotalAccepted;
    private javax.swing.JLabel lblTotalDelivered;
    private javax.swing.JLabel lblTotalRejected;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lblVerifiedBy;
    private javax.swing.JLabel lbldate;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JTable tblmovements;
    private javax.swing.JTextField txtDeliveryDate;
    private javax.swing.JTextField txtDeliveryReference;
    private javax.swing.JTextField txtDestination;
    private javax.swing.JTextField txtReceiptNo;
    private javax.swing.JTextField txtSupplier;
    // End of variables declaration//GEN-END:variables
}

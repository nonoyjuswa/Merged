
package com.mycompany.myostockmanagement.gui;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import com.mycompany.myostockmanagement.service.DashboardService;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends javax.swing.JFrame {

    private Timer clockTimer;
    private final DashboardService dashboardService = new DashboardService();
    private final String fullName;
    private final String role;
    private String currentEmployeeId = "";

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(MainFrame.class.getName());

    // Constructor: initialize the GUI first
    public MainFrame(String f_name, String role, String employee_id) {

        initComponents();

        this.fullName = f_name == null || f_name.trim().isEmpty() ? "User" : f_name;
        this.role = role == null ? "User" : role;

        // Display the signed-in user's information
        lblUsername.setText(
                f_name == null || f_name.trim().isEmpty()
                        ? "User"
                        : f_name
        );

        lblUsers.setText(
                (role == null ? "User" : role)
                + " | "
                + (employee_id == null ? "" : employee_id)
        );

        currentEmployeeId = employee_id == null ? "" : employee_id;
        SessionContext.setSession(currentEmployeeId, this.fullName, this.role);
        startClock();
        wireNavigationButtons();
        loadRestockingData();
        loadLatestMovements();

        setLocationRelativeTo(null);
    }

    // Display the current date and time
    private void startClock() {

        DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("HH:mm:ss");

        DateTimeFormatter dateFormat =
                DateTimeFormatter.ofPattern("EEE dd MMM yyyy", Locale.ENGLISH);

        Runnable updateClock = () -> {
            LocalDateTime now = LocalDateTime.now();

            clock.setText(now.format(timeFormat));
            lbldate.setText(now.format(dateFormat));
        };

        updateClock.run();

        clockTimer = new Timer(1000, e -> updateClock.run());
        clockTimer.start();
    }

    // Dashboard data is loaded through DAO classes.
    private void loadLatestMovements() {
        DefaultTableModel model = (DefaultTableModel) tblmovements.getModel();
        model.setRowCount(0);
        try {
            for (Object[] row : dashboardService.latestMovements(10)) {
                model.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Unable to load latest movements:\n" + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadRestockingData() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        try {
            for (Object[] row : dashboardService.restockingProducts()) {
                model.addRow(row);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Unable to load restocking data:\n" + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        contentPanel = new javax.swing.JPanel();
        btnAllProducts = new javax.swing.JButton();
        btnallSuppliers = new javax.swing.JButton();
        lblTitle = new javax.swing.JLabel();
        lblUsers = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lbllatestmovements = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblmovements = new javax.swing.JTable();
        needsrestockingpanel = new javax.swing.JPanel();
        tblrestocking = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        lblforRestocking = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        btnAllUsers = new javax.swing.JButton();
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
        tblmovements1 = new javax.swing.JTable();
        lblSubtitle4 = new javax.swing.JLabel();
        lblSubtitle5 = new javax.swing.JLabel();
        lblSubtitle6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        contentPanel.setForeground(new java.awt.Color(51, 153, 255));
        contentPanel.setPreferredSize(new java.awt.Dimension(1200, 750));

        btnAllProducts.setBackground(new java.awt.Color(51, 204, 255));
        btnAllProducts.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAllProducts.setForeground(new java.awt.Color(255, 255, 255));
        btnAllProducts.setText("PRODUCTS");
        btnAllProducts.setBorderPainted(false);
        btnAllProducts.setFocusPainted(false);
        btnAllProducts.addActionListener(this::btnAllProductsActionPerformed);

        btnallSuppliers.setBackground(new java.awt.Color(51, 204, 255));
        btnallSuppliers.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnallSuppliers.setForeground(new java.awt.Color(255, 255, 255));
        btnallSuppliers.setText("SUPPLIERS");
        btnallSuppliers.setBorderPainted(false);
        btnallSuppliers.setFocusPainted(false);
        btnallSuppliers.addActionListener(this::btnallSuppliersActionPerformed);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setText("DASHBOARD");

        lblUsers.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblUsers.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblUsers.setText("Admin | ADM-404");

        lbllatestmovements.setFont(new java.awt.Font("Segoe UI Black", 2, 14)); // NOI18N
        lbllatestmovements.setText("LATEST MOVEMENTS");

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
        jScrollPane1.setViewportView(tblmovements);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Product", "Rack", "Onhand", "Status"
            }
        ));
        tblrestocking.setViewportView(jTable1);

        javax.swing.GroupLayout needsrestockingpanelLayout = new javax.swing.GroupLayout(needsrestockingpanel);
        needsrestockingpanel.setLayout(needsrestockingpanelLayout);
        needsrestockingpanelLayout.setHorizontalGroup(
            needsrestockingpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(needsrestockingpanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tblrestocking, javax.swing.GroupLayout.DEFAULT_SIZE, 422, Short.MAX_VALUE)
                .addContainerGap())
        );
        needsrestockingpanelLayout.setVerticalGroup(
            needsrestockingpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tblrestocking, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );

        lblforRestocking.setFont(new java.awt.Font("Segoe UI Black", 2, 14)); // NOI18N
        lblforRestocking.setText("for RESTOCKING");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 601, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbllatestmovements, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(needsrestockingpanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(lblforRestocking, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(243, 243, 243)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbllatestmovements)
                    .addComponent(lblforRestocking))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(needsrestockingpanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel1.setText("Welcome to JMMS_Hardware");

        btnAllUsers.setBackground(new java.awt.Color(102, 204, 255));
        btnAllUsers.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAllUsers.setForeground(new java.awt.Color(255, 255, 255));
        btnAllUsers.setText("USERS");

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(contentPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(contentPanelLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(contentPanelLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAllProducts, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(contentPanelLayout.createSequentialGroup()
                                .addComponent(btnallSuppliers, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAllUsers, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblUsers, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle)
                .addGap(1, 1, 1)
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(lblUsers))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAllUsers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnAllProducts, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnallSuppliers, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        sidebarPanel.setBackground(new java.awt.Color(51, 153, 255));
        sidebarPanel.setMinimumSize(new java.awt.Dimension(250, 0));

        btndashboard.setText("DASHBOARD");
        btndashboard.setFocusPainted(false);
        btndashboard.setMargin(new java.awt.Insets(5, 12, 5, 5));
        btndashboard.setPreferredSize(new java.awt.Dimension(220, 40));

        btnPRODUCTS1.setText("PRODUCTS");

        btnSUPPLIERS1.setText("SUPPLIERS");
        btnSUPPLIERS1.addActionListener(this::btnSUPPLIERS1ActionPerformed);

        btnREPORTS1.setText("REPORTS");
        btnREPORTS1.addActionListener(this::btnREPORTS1ActionPerformed);

        btnusers.setText("USERS");
        btnusers.addActionListener(this::btnusersActionPerformed);

        btnSignout.setText("SIGN OUT");
        btnSignout.addActionListener(this::btnSignoutActionPerformed);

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
        btnstockdjustment.addActionListener(this::btnstockdjustmentActionPerformed);

        btngoodsreceiving.setText("GOODS RECEIVING");
        btngoodsreceiving.addActionListener(this::btngoodsreceivingActionPerformed);

        btnstockissuance.setText("STOCK ISSUANCE");
        btnstockissuance.addActionListener(this::btnstockissuanceActionPerformed);

        btnastocktransfer.setText("STOCK TRANSFER");
        btnastocktransfer.addActionListener(this::btnastocktransferActionPerformed);

        lblSubtitle1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle1.setText("Overview");

        lblSubtitle3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle3.setText("Registry");

        tblmovements1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane8.setViewportView(tblmovements1);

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
                .addContainerGap()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1065, Short.MAX_VALUE)
                .addGap(53, 53, 53))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 776, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void wireNavigationButtons() {
        // The dashboard button refreshes the current dashboard; other sidebar
        // buttons are connected by their generated action handlers below.
        btndashboard.addActionListener(e -> {
            loadRestockingData();
            loadLatestMovements();
        });
        btnAllUsers.addActionListener(e -> NavigationHelper.navigate(this, new USERS()));
        btnPRODUCTS1.addActionListener(e -> NavigationHelper.navigate(this, new PRODUCTS()));
    }


     private void showTableDialog(String title, javax.swing.JTable table) {
        table.setRowHeight(26);
        table.setFont(table.getFont().deriveFont(14f));
        table.getTableHeader().setFont(table.getTableHeader().getFont().deriveFont(java.awt.Font.BOLD, 14f));
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);

        // Size each column to fit its content
        for (int c = 0; c < table.getColumnCount(); c++) {
            javax.swing.table.TableColumn col = table.getColumnModel().getColumn(c);
            int max = table.getTableHeader().getDefaultRenderer()
                    .getTableCellRendererComponent(table, col.getHeaderValue(), false, false, 0, c).getPreferredSize().width;
            for (int r = 0; r < table.getRowCount(); r++) {
                max = Math.max(max, table.getCellRenderer(r, c)
                        .getTableCellRendererComponent(table, table.getValueAt(r, c), false, false, r, c).getPreferredSize().width);
            }
            col.setPreferredWidth(max + 30);
        }

        java.awt.Dimension screen = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        javax.swing.JDialog dialog = new javax.swing.JDialog(this, title, true);
        dialog.setLayout(new java.awt.BorderLayout());
        dialog.add(new javax.swing.JScrollPane(table), java.awt.BorderLayout.CENTER);
        javax.swing.JButton ok = new javax.swing.JButton("OK");
        ok.addActionListener(e -> dialog.dispose());
        javax.swing.JPanel south = new javax.swing.JPanel();
        south.add(ok);
        dialog.add(south, java.awt.BorderLayout.SOUTH);
        dialog.setSize((int) (screen.width * 0.8), (int) (screen.height * 0.7));
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void showRackMap() {
        try {
            java.util.List<Object[]> inventoryRows = dashboardService.stockByRack();
            DefaultTableModel model = new DefaultTableModel(
                    new Object[]{"Inventory ID", "Product ID", "Product", "Rack", "Quantity", "Updated At"}, 0) {
                @Override public boolean isCellEditable(int row, int column) { return false; }
            };
            for (Object[] row : inventoryRows) model.addRow(row);
            
            JTable table = new JTable(model);
            table.setAutoCreateRowSorter(true);
            showTableDialog("Stock by Rack", table);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Rack Map Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showLedger() {
        try {
            Object[][] rows = dashboardService.latestMovements(200);
            DefaultTableModel model = new DefaultTableModel(
                    new Object[]{"Date", "Time", "Movement", "Product", "Quantity", "Rack", "Employee"}, 0) {
                @Override public boolean isCellEditable(int row, int column) { return false; }
            };
            for (Object[] row : rows) model.addRow(row);
            JTable table = new JTable(model);
            table.setAutoCreateRowSorter(true);
            showTableDialog("Stock Movement Ledger", table);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ledger Error", JOptionPane.ERROR_MESSAGE);
        }
    }

       
    private void btnAllProductsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAllProductsActionPerformed
        NavigationHelper.navigate(this, new PRODUCTS());
    }//GEN-LAST:event_btnAllProductsActionPerformed

    private void btnallSuppliersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnallSuppliersActionPerformed
        NavigationHelper.navigate(this, new SUPPLIERS());
    }//GEN-LAST:event_btnallSuppliersActionPerformed

    private void btnSUPPLIERS1ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new SUPPLIERS());
    }//GEN-LAST:event_btnSUPPLIERS1ActionPerformed

    private void btnREPORTS1ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new REPORTS());
    }//GEN-LAST:event_btnREPORTS1ActionPerformed

    private void btnusersActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new USERS());
    }//GEN-LAST:event_btnusersActionPerformed

    private void btnSignoutActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.signOut(this);
    }//GEN-LAST:event_btnSignoutActionPerformed

    private void btnstockdjustmentActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new StockAdjustmentFrame(fullName, role, currentEmployeeId));
    }//GEN-LAST:event_btnstockdjustmentActionPerformed

    private void btngoodsreceivingActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new GoodsReceivingFrame());
    }//GEN-LAST:event_btngoodsreceivingActionPerformed

    private void btnstockissuanceActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new StockIssuance());
    }//GEN-LAST:event_btnstockissuanceActionPerformed

    private void btnastocktransferActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new StockTransfer());
    }//GEN-LAST:event_btnastocktransferActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> { new LoginFrame().setVisible(true); });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAllProducts;
    private javax.swing.JButton btnAllUsers;
    private javax.swing.JButton btnPRODUCTS1;
    private javax.swing.JButton btnREPORTS1;
    private javax.swing.JButton btnSUPPLIERS1;
    private javax.swing.JButton btnSignout;
    private javax.swing.JButton btnallSuppliers;
    private javax.swing.JButton btnastocktransfer;
    private javax.swing.JButton btndashboard;
    private javax.swing.JButton btngoodsreceiving;
    private javax.swing.JButton btnstockdjustment;
    private javax.swing.JButton btnstockissuance;
    private javax.swing.JButton btnusers;
    private javax.swing.JLabel clock;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JPanel datetimePanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblClock;
    private javax.swing.JLabel lblDateTimeTitle;
    private javax.swing.JLabel lblSignedinas;
    private javax.swing.JLabel lblSubtitle1;
    private javax.swing.JLabel lblSubtitle3;
    private javax.swing.JLabel lblSubtitle4;
    private javax.swing.JLabel lblSubtitle5;
    private javax.swing.JLabel lblSubtitle6;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTitle1;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lblUsers;
    private javax.swing.JLabel lbldate;
    private javax.swing.JLabel lblforRestocking;
    private javax.swing.JLabel lbllatestmovements;
    private javax.swing.JPanel needsrestockingpanel;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JTable tblmovements;
    private javax.swing.JTable tblmovements1;
    private javax.swing.JScrollPane tblrestocking;
    // End of variables declaration//GEN-END:variables
}

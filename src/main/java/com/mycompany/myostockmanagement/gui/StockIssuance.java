/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.myostockmanagement.gui;

import com.mycompany.myostockmanagement.dao.StockIssuanceDAO;
import com.mycompany.myostockmanagement.model.IssuanceItem;
import com.mycompany.myostockmanagement.service.StockIssuanceService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author maiu
 */
public class StockIssuance extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StockIssuance.class.getName());
    private final StockIssuanceService issuanceService = new StockIssuanceService();
    private final List<StockIssuanceDAO.ProductOption> productOptions = new ArrayList<>();

    /**
     * Creates new form StockIssuance
     */
    public StockIssuance() {
        initComponents();
        NavigationHelper.wireDashboardAndProducts(this, btndashboard1, btnPRODUCTS2);
        NavigationHelper.wireSessionAndClock(this, lblUsername1, lbldate1, clock1);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initializeIssuanceForm();
        btnclear_newissuance.addActionListener(e -> clearIssuanceForm());
        btnsave_issuance.addActionListener(e -> saveAndPostIssuance());
        choice2.addItemListener(e -> updateAvailableStock());
        lblUsername1.setText(SessionContext.getFullName());
    }

    private void initializeIssuanceForm() {
        issuancedate.setText(LocalDate.now().toString());
        issuancedate.setEditable(false);
        issuancenumber.setEditable(false);
        try {
            issuancenumber.setText(issuanceService.nextReference());
            productOptions.clear(); productOptions.addAll(issuanceService.products());
            choice2.removeAll();
            for (StockIssuanceDAO.ProductOption product : productOptions) choice2.add(product.toString());
            choice1.removeAll(); choice1.add(SessionContext.getFullName()); choice1.setEnabled(false);
            purposetxtfield.setText(""); issuedtoplace.setText("");
            DefaultTableModel model = new DefaultTableModel(new Object[]{"Product ID","Product","Available","QTY Stock Issued","Time and Date"},0) {
                @Override public boolean isCellEditable(int row,int column){return false;}
            };
            tblissued_items.setModel(model);
            tblissued_items.removeColumn(tblissued_items.getColumnModel().getColumn(0));
            available_stock.setEditable(false); available_stock.setText("0");
            available_stock1.setText("");
            updateAvailableStock();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this,"Unable to load issuance data: "+ex.getMessage(),"Database Error",JOptionPane.ERROR_MESSAGE); }
    }

    private StockIssuanceDAO.ProductOption selectedProduct() {
        int index=choice2.getSelectedIndex();
        return index>=0 && index<productOptions.size()?productOptions.get(index):null;
    }
    private void updateAvailableStock() {
        StockIssuanceDAO.ProductOption p=selectedProduct();
        available_stock.setText(p==null?"0":String.valueOf(p.available()));
    }
    private void addSelectedItem() {
        StockIssuanceDAO.ProductOption p=selectedProduct();
        if(p==null) throw new IllegalArgumentException("Select a product.");
        int qty;
        try { qty=Integer.parseInt(available_stock1.getText().trim()); }
        catch(NumberFormatException ex){throw new IllegalArgumentException("Enter a valid whole-number issue quantity.");}
        if(qty<=0) throw new IllegalArgumentException("Issue quantity must be greater than zero.");
        DefaultTableModel m=(DefaultTableModel)tblissued_items.getModel();
        for(int i=0;i<m.getRowCount();i++) if(((Number)m.getValueAt(i,0)).intValue()==p.id()) {
            int total=((Number)m.getValueAt(i,3)).intValue()+qty;
            if(total>p.available()) throw new IllegalArgumentException("Requested quantity exceeds available stock for "+p.name()+".");
            m.setValueAt(total,i,3); m.setValueAt(java.time.LocalDateTime.now().toString(),i,4); available_stock1.setText(""); return;
        }
        if(qty>p.available()) throw new IllegalArgumentException("Insufficient stock. Available: "+p.available());
        m.addRow(new Object[]{p.id(),p.name(),p.available(),qty,java.time.LocalDateTime.now().toString()});
        available_stock1.setText("");
    }
    private void clearIssuanceForm() {
        ((DefaultTableModel)tblissued_items.getModel()).setRowCount(0);
        issuedtoplace.setText(""); purposetxtfield.setText(""); available_stock1.setText("");
        try { issuancenumber.setText(issuanceService.nextReference()); } catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}
    }
    private void saveAndPostIssuance() {
        try {
            DefaultTableModel m=(DefaultTableModel)tblissued_items.getModel();
            List<IssuanceItem> items=new ArrayList<>();
            for(int i=0;i<m.getRowCount();i++) items.add(new IssuanceItem(((Number)m.getValueAt(i,0)).intValue(),String.valueOf(m.getValueAt(i,1)),((Number)m.getValueAt(i,2)).intValue(),((Number)m.getValueAt(i,3)).intValue()));
            if(JOptionPane.showConfirmDialog(this,"Post this issuance? Stock will be deducted immediately.","Confirm Stock Issuance",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION)return;
            issuanceService.post(issuancenumber.getText(),LocalDate.parse(issuancedate.getText()),issuedtoplace.getText(),purposetxtfield.getText(),SessionContext.getEmployeeId(),items);
            JOptionPane.showMessageDialog(this,"Stock issuance posted successfully.\nReference: "+issuancenumber.getText());
            clearIssuanceForm(); initializeIssuanceForm();
        } catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage(),"Issuance Failed",JOptionPane.ERROR_MESSAGE);}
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
        stockissuancepanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jSplitPane1 = new javax.swing.JSplitPane();
        jPanel2 = new javax.swing.JPanel();
        issuancenumber = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        issuancedate = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        issuedtoplace = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        purposetxtfield = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        choice1 = new java.awt.Choice();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        additempanel = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        choice2 = new java.awt.Choice();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        available_stock = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        available_stock1 = new javax.swing.JTextField();
        addtostockissuance = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblissued_items = new javax.swing.JTable();
        btnclear_newissuance = new javax.swing.JButton();
        btnsave_issuance = new javax.swing.JButton();
        sidebarPanel1 = new javax.swing.JPanel();
        btndashboard1 = new javax.swing.JButton();
        btnPRODUCTS2 = new javax.swing.JButton();
        btnSUPPLIERS2 = new javax.swing.JButton();
        btnREPORTS2 = new javax.swing.JButton();
        btnusers = new javax.swing.JButton();
        btnSignout1 = new javax.swing.JButton();
        lblTitle2 = new javax.swing.JLabel();
        datetimePanel1 = new javax.swing.JPanel();
        lblClock1 = new javax.swing.JLabel();
        lblDateTimeTitle1 = new javax.swing.JLabel();
        lbldate1 = new javax.swing.JLabel();
        clock1 = new javax.swing.JLabel();
        lblSignedinas1 = new javax.swing.JLabel();
        lblUsername1 = new javax.swing.JLabel();
        btnstockdjustment1 = new javax.swing.JButton();
        btngoodsreceiving1 = new javax.swing.JButton();
        btnstockissuance1 = new javax.swing.JButton();
        btnastocktransfer1 = new javax.swing.JButton();
        lblSubtitle2 = new javax.swing.JLabel();
        lblSubtitle7 = new javax.swing.JLabel();
        jScrollPane9 = new javax.swing.JScrollPane();
        tblmovements1 = new javax.swing.JTable();
        lblSubtitle8 = new javax.swing.JLabel();
        lblSubtitle9 = new javax.swing.JLabel();
        lblSubtitle10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1026, 1042));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 801, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 6, Short.MAX_VALUE)
        );

        stockissuancepanel.setBackground(new java.awt.Color(255, 255, 255));
        stockissuancepanel.setPreferredSize(new java.awt.Dimension(895, 521));

        lblTitle.setBackground(new java.awt.Color(102, 204, 255));
        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setText("STOCK ISSUANCE");

        issuancenumber.addActionListener(this::issuancenumberActionPerformed);

        jLabel1.setText("Issuance number ");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel2.setText("ISSUANCE DETAILS");

        jLabel3.setText("Issuance date");

        issuancedate.addActionListener(this::issuancedateActionPerformed);

        jLabel4.setText("Issued To");

        issuedtoplace.addActionListener(this::issuedtoplaceActionPerformed);

        jLabel5.setText("Issued By");

        purposetxtfield.addActionListener(this::purposetxtfieldActionPerformed);

        jLabel6.setText("Purpose");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(choice1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(issuancenumber)
                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(issuancedate, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                        .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(issuedtoplace, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                        .addComponent(purposetxtfield, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                        .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(issuancenumber, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(issuancedate, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(issuedtoplace, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(purposetxtfield, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(choice1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(200, Short.MAX_VALUE))
        );

        jSplitPane1.setLeftComponent(jPanel2);

        jPanel3.setLayout(new java.awt.CardLayout());

        jPanel4.setPreferredSize(new java.awt.Dimension(493, 284));

        additempanel.setAutoscrolls(true);
        additempanel.setPreferredSize(new java.awt.Dimension(852, 657));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("ADD ITEM ");

        jLabel9.setText("Products");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setText("ISSUED ITEMS");

        jLabel10.setText("Available");

        available_stock.addActionListener(this::available_stockActionPerformed);

        jLabel8.setText("Quantity");

        available_stock1.addActionListener(this::available_stock1ActionPerformed);

        addtostockissuance.setBackground(new java.awt.Color(102, 204, 255));
        addtostockissuance.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        addtostockissuance.setText("ADD ITEM");
        addtostockissuance.addActionListener(this::addtostockissuanceActionPerformed);

        tblissued_items.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Product", "Available", "QTY Stock Issued", "Time and Date"
            }
        ));
        jScrollPane2.setViewportView(tblissued_items);

        btnclear_newissuance.setBackground(new java.awt.Color(255, 0, 0));
        btnclear_newissuance.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnclear_newissuance.setText("CLEAR");

        btnsave_issuance.setBackground(new java.awt.Color(51, 153, 255));
        btnsave_issuance.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnsave_issuance.setText("SAVE AND POST ISSUANCE");

        javax.swing.GroupLayout additempanelLayout = new javax.swing.GroupLayout(additempanel);
        additempanel.setLayout(additempanelLayout);
        additempanelLayout.setHorizontalGroup(
            additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(additempanelLayout.createSequentialGroup()
                .addGroup(additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(additempanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 603, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(additempanelLayout.createSequentialGroup()
                                .addGroup(additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(choice2, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(additempanelLayout.createSequentialGroup()
                                        .addComponent(available_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(available_stock1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(additempanelLayout.createSequentialGroup()
                                        .addGap(9, 9, 9)
                                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addComponent(addtostockissuance, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, additempanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnclear_newissuance)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnsave_issuance)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        additempanelLayout.setVerticalGroup(
            additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(additempanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGroup(additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(additempanelLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(choice2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(additempanelLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(addtostockissuance, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, additempanelLayout.createSequentialGroup()
                                .addGroup(additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel10))
                                .addGap(2, 2, 2)
                                .addGroup(additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(available_stock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(available_stock1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(additempanelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel9)))
                .addGap(25, 25, 25)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(additempanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnclear_newissuance)
                    .addComponent(btnsave_issuance))
                .addContainerGap(54, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(additempanel, javax.swing.GroupLayout.PREFERRED_SIZE, 619, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(additempanel, javax.swing.GroupLayout.DEFAULT_SIZE, 557, Short.MAX_VALUE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel4, "card2");

        jSplitPane1.setRightComponent(jPanel3);

        jTabbedPane1.addTab("New Issuance", jSplitPane1);

        javax.swing.GroupLayout stockissuancepanelLayout = new javax.swing.GroupLayout(stockissuancepanel);
        stockissuancepanel.setLayout(stockissuancepanelLayout);
        stockissuancepanelLayout.setHorizontalGroup(
            stockissuancepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stockissuancepanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(stockissuancepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 873, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(7, Short.MAX_VALUE))
        );
        stockissuancepanelLayout.setVerticalGroup(
            stockissuancepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stockissuancepanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 619, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(135, Short.MAX_VALUE))
        );

        sidebarPanel1.setBackground(new java.awt.Color(51, 153, 255));
        sidebarPanel1.setMinimumSize(new java.awt.Dimension(250, 0));

        btndashboard1.setText("DASHBOARD");
        btndashboard1.setFocusPainted(false);
        btndashboard1.setMargin(new java.awt.Insets(5, 12, 5, 5));
        btndashboard1.setPreferredSize(new java.awt.Dimension(220, 40));

        btnPRODUCTS2.setText("PRODUCTS");

        btnSUPPLIERS2.setText("SUPPLIERS");
        btnSUPPLIERS2.addActionListener(this::btnSUPPLIERS2ActionPerformed);

        btnREPORTS2.setText("REPORTS");
        btnREPORTS2.addActionListener(this::btnREPORTS2ActionPerformed);

        btnusers.setText("USERS");
        btnusers.addActionListener(this::btnusersActionPerformed);

        btnSignout1.setText("SIGN OUT");
        btnSignout1.addActionListener(this::btnSignout1ActionPerformed);

        lblTitle2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle2.setText("JMMS_Hardware");
        lblTitle2.setPreferredSize(new java.awt.Dimension(250, 32));

        datetimePanel1.setPreferredSize(new java.awt.Dimension(230, 125));

        lblDateTimeTitle1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDateTimeTitle1.setText("Date and Time:");

        lbldate1.setText("date");

        clock1.setText("time");

        javax.swing.GroupLayout datetimePanel1Layout = new javax.swing.GroupLayout(datetimePanel1);
        datetimePanel1.setLayout(datetimePanel1Layout);
        datetimePanel1Layout.setHorizontalGroup(
            datetimePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(datetimePanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(datetimePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblClock1)
                    .addComponent(lblDateTimeTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clock1, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(lbldate1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        datetimePanel1Layout.setVerticalGroup(
            datetimePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(datetimePanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblDateTimeTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbldate1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clock1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(72, 72, 72)
                .addComponent(lblClock1))
        );

        lblSignedinas1.setText("Signed In As:");

        lblUsername1.setText("name");

        btnstockdjustment1.setText("STOCK ADJUSTMENT");
        btnstockdjustment1.addActionListener(this::btnstockdjustment1ActionPerformed);

        btngoodsreceiving1.setText("GOODS RECEIVING");
        btngoodsreceiving1.addActionListener(this::btngoodsreceiving1ActionPerformed);

        btnstockissuance1.setText("STOCK ISSUANCE");
        btnstockissuance1.addActionListener(this::btnstockissuance1ActionPerformed);

        btnastocktransfer1.setText("STOCK TRANSFER");
        btnastocktransfer1.addActionListener(this::btnastocktransfer1ActionPerformed);

        lblSubtitle2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle2.setText("Overview");

        lblSubtitle7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle7.setText("Registry");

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
        jScrollPane9.setViewportView(tblmovements1);

        lblSubtitle8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle8.setText("Admins");

        lblSubtitle9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle9.setText("Reports");

        lblSubtitle10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle10.setText("Inventory");

        javax.swing.GroupLayout sidebarPanel1Layout = new javax.swing.GroupLayout(sidebarPanel1);
        sidebarPanel1.setLayout(sidebarPanel1Layout);
        sidebarPanel1Layout.setHorizontalGroup(
            sidebarPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(sidebarPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle2, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSubtitle2)
                    .addComponent(lblSubtitle7)
                    .addGroup(sidebarPanel1Layout.createSequentialGroup()
                        .addGroup(sidebarPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(sidebarPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(datetimePanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                .addComponent(btnusers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnastocktransfer1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnstockdjustment1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnREPORTS2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSUPPLIERS2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnPRODUCTS2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btndashboard1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnstockissuance1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btngoodsreceiving1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(btnSignout1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblSignedinas1, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblUsername1, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblSubtitle8)
                            .addComponent(lblSubtitle9)
                            .addComponent(lblSubtitle10))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 601, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        sidebarPanel1Layout.setVerticalGroup(
            sidebarPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarPanel1Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblTitle2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btndashboard1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle7)
                .addGroup(sidebarPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarPanel1Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(btnPRODUCTS2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSUPPLIERS2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblSubtitle10)
                        .addGap(4, 4, 4)
                        .addComponent(btngoodsreceiving1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnstockissuance1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnastocktransfer1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnstockdjustment1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSubtitle9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnREPORTS2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSubtitle8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnusers, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(datetimePanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSignedinas1)
                        .addGap(34, 34, 34)
                        .addComponent(lblUsername1, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)
                        .addComponent(btnSignout1)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, sidebarPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane9)
                        .addGap(14, 14, 14))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(1119, 1119, 1119)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(sidebarPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(stockissuancepanel, javax.swing.GroupLayout.PREFERRED_SIZE, 886, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(stockissuancepanel, javax.swing.GroupLayout.DEFAULT_SIZE, 798, Short.MAX_VALUE)
                        .addGap(1611, 1611, 1611))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(sidebarPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void purposetxtfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_purposetxtfieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_purposetxtfieldActionPerformed

    private void issuedtoplaceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_issuedtoplaceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_issuedtoplaceActionPerformed

    private void issuancedateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_issuancedateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_issuancedateActionPerformed

    private void issuancenumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_issuancenumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_issuancenumberActionPerformed

    private void addtostockissuanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addtostockissuanceActionPerformed
        try { addSelectedItem(); } catch (IllegalArgumentException ex) { JOptionPane.showMessageDialog(this,ex.getMessage(),"Invalid Issuance Item",JOptionPane.WARNING_MESSAGE); }
    }//GEN-LAST:event_addtostockissuanceActionPerformed

    private void available_stock1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_available_stock1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_available_stock1ActionPerformed

    private void available_stockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_available_stockActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_available_stockActionPerformed

    private void btnSUPPLIERS2ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new SUPPLIERS());
    }                                             

    private void btnREPORTS2ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new REPORTS());
    }                                           

    private void btnusers1ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new USERS());
    }                                         

    private void btnSignout1ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.signOut(this);
    }                                           

    private void btnstockdjustment1ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new StockAdjustmentFrame());
    }                                                  

    private void btngoodsreceiving1ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new GoodsReceivingFrame());
    }                                                  

    private void btnstockissuance1ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new StockIssuance());
    }                                                 

    private void btnastocktransfer1ActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new StockTransfer());
    }                                                  

    /**
     * @param args the command line arguments
     */

    private void btnusersActionPerformed(java.awt.event.ActionEvent evt) {
        NavigationHelper.navigate(this, new USERS());
    }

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
        java.awt.EventQueue.invokeLater(() -> new StockIssuance().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel additempanel;
    private javax.swing.JButton addtostockissuance;
    private javax.swing.JTextField available_stock;
    private javax.swing.JTextField available_stock1;
    private javax.swing.JButton btnPRODUCTS2;
    private javax.swing.JButton btnREPORTS2;
    private javax.swing.JButton btnSUPPLIERS2;
    private javax.swing.JButton btnSignout1;
    private javax.swing.JButton btnastocktransfer1;
    private javax.swing.JButton btnclear_newissuance;
    private javax.swing.JButton btndashboard1;
    private javax.swing.JButton btngoodsreceiving1;
    private javax.swing.JButton btnsave_issuance;
    private javax.swing.JButton btnstockdjustment1;
    private javax.swing.JButton btnstockissuance1;
    private javax.swing.JButton btnusers;
    private java.awt.Choice choice1;
    private java.awt.Choice choice2;
    private javax.swing.JLabel clock1;
    private javax.swing.JPanel datetimePanel1;
    private javax.swing.JTextField issuancedate;
    private javax.swing.JTextField issuancenumber;
    private javax.swing.JTextField issuedtoplace;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblClock1;
    private javax.swing.JLabel lblDateTimeTitle1;
    private javax.swing.JLabel lblSignedinas1;
    private javax.swing.JLabel lblSubtitle10;
    private javax.swing.JLabel lblSubtitle2;
    private javax.swing.JLabel lblSubtitle7;
    private javax.swing.JLabel lblSubtitle8;
    private javax.swing.JLabel lblSubtitle9;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTitle2;
    private javax.swing.JLabel lblUsername1;
    private javax.swing.JLabel lbldate1;
    private javax.swing.JTextField purposetxtfield;
    private javax.swing.JPanel sidebarPanel1;
    private javax.swing.JPanel stockissuancepanel;
    private javax.swing.JTable tblissued_items;
    private javax.swing.JTable tblmovements1;
    // End of variables declaration//GEN-END:variables
}

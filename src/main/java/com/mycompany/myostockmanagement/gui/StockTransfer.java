/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.myostockmanagement.gui;
import com.mycompany.myostockmanagement.service.StockTransferService;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

import javax.swing.JComboBox;
import java.awt.print.PrinterException;
import java.text.MessageFormat;
import javax.swing.JTable;

/**
 *
 * @author acer
 */
public class StockTransfer extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StockTransfer.class.getName());
    private final StockTransferService transferService = new StockTransferService();

    /**
     * Creates new form StockTransfer
     */
    public StockTransfer() {
        initComponents();
        NavigationHelper.wireDashboardAndProducts(this, btndashboard, btnPRODUCTS1);
        NavigationHelper.wireSessionAndClock(this, lblUsername, lbldate, clock);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        loadStockTransfers();
        loadPendingTransfers();
         setupDraftTable();
    loadDraftTransfers();
    loadApprovedTransfers();
    loadInTransitTransfers();
    loadRejectedTransfers();
    loadCompletedTransfers();
    }
    private void showStockTransferPreview(String transferNo) {
        try {
            String report = transferService.reportText(transferNo);
            javax.swing.JTextArea area = new javax.swing.JTextArea(report);
            area.setFont(new java.awt.Font("Monospaced",java.awt.Font.PLAIN,13)); area.setEditable(false); area.setMargin(new java.awt.Insets(25,25,25,25));
            javax.swing.JFrame preview = new javax.swing.JFrame("Stock Transfer Report Preview - "+transferNo);
            preview.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE); preview.add(new javax.swing.JScrollPane(area)); preview.setSize(850,650); preview.setLocationRelativeTo(this); preview.setVisible(true);
        } catch(SQLException ex) { JOptionPane.showMessageDialog(this,"Error generating document preview: "+ex.getMessage()); }
    }
    private void loadRejectedTransfers() {
        loadTransferRows(tblRejectedTransfers, "REJECTED");
    }
    private void printStockTransferReport(String transferNo) {
        try {
            javax.swing.JTextArea area = new javax.swing.JTextArea(transferService.reportText(transferNo));
            area.setFont(new java.awt.Font("Monospaced",java.awt.Font.PLAIN,10)); area.setEditable(false);
            boolean printed=area.print(new MessageFormat("JMMS Hardware - Stock Transfer Report"),new MessageFormat("Page {0}"));
            if(printed)JOptionPane.showMessageDialog(this,"Stock transfer report printed successfully.");
        } catch(SQLException ex) { JOptionPane.showMessageDialog(this,"Error generating report: "+ex.getMessage()); }
        catch(PrinterException ex) { JOptionPane.showMessageDialog(this,"Printing failed: "+ex.getMessage()); }
    }
    private void loadCompletedTransfers() {
        loadTransferRows(tblCompletedTransfers, "COMPLETED");
    }
    private void loadInTransitTransfers() {
        loadTransferRows(tblInTransitTransfers, "IN TRANSIT");
    }
    public void loadStockTransfers() {
        loadTransferRows(tblStockTransfers, "ALL");
    }
    public void loadDraftTransfers() {
        loadTransferRows(tblDraftTransfers, "DRAFT");
    }
    private void loadApprovedTransfers() {
        loadTransferRows(tblApprovedTransfers, "APPROVED");
    }
    private void loadTransferRows(JTable table, String status) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        try {
            for (Object[] row : transferService.findRows(status)) {
                if (table == tblStockTransfers) {
                    model.addRow(new Object[]{row[0],row[1],row[2],row[3],row[4],row[5],row[6],row[7],row[8]});
                } else if (table == tblDraftTransfers) {
                    model.addRow(new Object[]{row[0],row[1],row[2],row[3],row[4],row[5],row[7],row[8]});
                } else if (table == tblPendingTransfers) {
                    model.addRow(new Object[]{row[0],row[1],row[2],row[3],row[4],row[5],row[6]});
                } else {
                    model.addRow(new Object[]{row[0],row[1],row[2],row[3],row[4],row[5],row[6]});
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,"Unable to load transfers: "+ex.getMessage(),"Database Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void setupDraftTable() {

    DefaultTableModel model = new DefaultTableModel(
        new Object[]{
            "Transfer No.",
            "Transfer Date",
            "Source Warehouse",
            "Destination Warehouse",
            "No. of Products",
            "Requested By",
            "Remarks",
            "Status"
        }, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblDraftTransfers.setModel(model);
}
    private void loadPendingTransfers() {
        loadTransferRows(tblPendingTransfers, "PENDING");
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
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblStockTransfers = new javax.swing.JTable();
        jButton9 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        tblDraftTransfers = new javax.swing.JTable();
        editDraft = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblPendingTransfers = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane8 = new javax.swing.JScrollPane();
        tblApprovedTransfers = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane9 = new javax.swing.JScrollPane();
        tblInTransitTransfers = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane10 = new javax.swing.JScrollPane();
        tblRejectedTransfers = new javax.swing.JTable();
        jPanel9 = new javax.swing.JPanel();
        jScrollPane11 = new javax.swing.JScrollPane();
        tblCompletedTransfers = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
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
        jScrollPane12 = new javax.swing.JScrollPane();
        tblmovements = new javax.swing.JTable();
        lblSubtitle4 = new javax.swing.JLabel();
        lblSubtitle5 = new javax.swing.JLabel();
        lblSubtitle6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblStockTransfers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Transfer no.", "Transfer Date", "Source Warehouse", "Destination Warehouse", "Number of Products", "Requested By", "Approved By", "STATUS", "Remarks"
            }
        ));
        jScrollPane1.setViewportView(tblStockTransfers);
        if (tblStockTransfers.getColumnModel().getColumnCount() > 0) {
            tblStockTransfers.getColumnModel().getColumn(6).setHeaderValue("Approved By");
        }

        jButton9.setText("Status");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 842, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton9)
                .addGap(23, 23, 23))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 618, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton9)
                .addContainerGap())
        );

        jTabbedPane1.addTab("All", jPanel3);

        tblDraftTransfers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Transfer no.", "Transfer Date", "Source Warehouse", "Destination Warehouse", "Number of Products", "Requested By", "STATUS", "Remarks"
            }
        ));
        jScrollPane7.setViewportView(tblDraftTransfers);

        editDraft.setText("Edit");
        editDraft.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editDraftActionPerformed(evt);
            }
        });

        jButton10.setText("Delete");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.DEFAULT_SIZE, 836, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(editDraft)
                        .addGap(15, 15, 15)
                        .addComponent(jButton10)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(editDraft)
                    .addComponent(jButton10)))
        );

        jTabbedPane1.addTab("Draft", jPanel4);

        tblPendingTransfers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Transfer No.", "Transfer Date", "Source Warehouse", "Destination Warehouse", "No. of Products", "Requested By", "Approved By"
            }
        ));
        jScrollPane3.setViewportView(tblPendingTransfers);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 836, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 359, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Pending Approval", jPanel5);

        tblApprovedTransfers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Transfer No.", "Transfer Date", "Source Warehouse", "Destination Warehouse", "No. of Products", "Requested By", "Approved By"
            }
        ));
        jScrollPane8.setViewportView(tblApprovedTransfers);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane8, javax.swing.GroupLayout.DEFAULT_SIZE, 836, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 359, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Approved", jPanel6);

        tblInTransitTransfers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Transfer No.", "Transfer Date", "Source Warehouse", "Destination Warehouse", "No. of Products", "Requested By", "Approved By"
            }
        ));
        jScrollPane9.setViewportView(tblInTransitTransfers);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 848, Short.MAX_VALUE)
            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel7Layout.createSequentialGroup()
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.DEFAULT_SIZE, 842, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 439, Short.MAX_VALUE)
            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("In-Transit", jPanel7);

        tblRejectedTransfers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Transfer No.", "Transfer Date", "Source Warehouse", "Destination Warehouse", "No. of Products", "Requested By", "Approved By"
            }
        ));
        jScrollPane10.setViewportView(tblRejectedTransfers);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 848, Short.MAX_VALUE)
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jScrollPane10, javax.swing.GroupLayout.DEFAULT_SIZE, 848, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 439, Short.MAX_VALUE)
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("Rejected", jPanel8);

        tblCompletedTransfers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Transfer No.", "Transfer Date", "Source Warehouse", "Destination Warehouse", "No. of Products", "Requested By", "Approved By"
            }
        ));
        jScrollPane11.setViewportView(tblCompletedTransfers);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 848, Short.MAX_VALUE)
            .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jScrollPane11, javax.swing.GroupLayout.DEFAULT_SIZE, 848, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 439, Short.MAX_VALUE)
            .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("Completed", jPanel9);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("STOCK TRANSFER");

        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("Correct the system quality when a physical count differs, or when stock must be written off for a documented reason.");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("Transactions ");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel10.setText("/");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        jLabel11.setText("Stock Transfer");

        jButton7.setText("Report");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setText("+ New Transfer");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTabbedPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(17, 17, 17)
                                        .addComponent(jLabel9)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel10)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel11))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel2Layout.createSequentialGroup()
                                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 629, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(0, 0, Short.MAX_VALUE))
                                            .addGroup(jPanel2Layout.createSequentialGroup()
                                                .addComponent(jLabel7)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jButton7)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jButton8)))))
                                .addGap(18, 18, 18))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 678, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))))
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
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton7)
                            .addComponent(jButton8)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addGap(12, 12, 12)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
        jScrollPane12.setViewportView(tblmovements);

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
                        .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 601, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                        .addComponent(jScrollPane12)
                        .addGap(14, 14, 14))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(sidebarPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
    CreateStockTransfer form = new CreateStockTransfer(this, null);
    form.setLocationRelativeTo(this);
    form.setVisible(true);
    }//GEN-LAST:event_jButton8ActionPerformed

    private void editDraftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editDraftActionPerformed
        int selectedRow = tblDraftTransfers.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a draft to edit.");
            return;
        }

        // Convert selected row to model index
        int modelRow =
        tblDraftTransfers.convertRowIndexToModel(selectedRow);

        // Get Transfer No from column 0
        String transferNo =
        tblDraftTransfers.getModel()
        .getValueAt(modelRow, 0).toString();

        // Open selected draft
        CreateStockTransfer form =
        new CreateStockTransfer(this, transferNo);

        form.setLocationRelativeTo(this);
        form.setVisible(true);
    }//GEN-LAST:event_editDraftActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed

        int selectedRow = tblStockTransfers.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a stock transfer first.");
            return;
        }

        int modelRow =
        tblStockTransfers.convertRowIndexToModel(selectedRow);

        String transferNo = tblStockTransfers.getModel()
        .getValueAt(modelRow, 0).toString();

        String currentStatus = tblStockTransfers.getModel()
        .getValueAt(modelRow, 7).toString();

        // Available status options
        String[] statuses;

        if (currentStatus.equals("PENDING")) {
            statuses = new String[]{"APPROVED", "REJECTED"};
        }else if (currentStatus.equals("APPROVED")) {
            statuses = new String[]{"IN TRANSIT", "CANCELLED"};
        } else if (currentStatus.equals("IN TRANSIT")) {
            statuses = new String[]{"COMPLETED", "CANCELLED"};
        } else {
            JOptionPane.showMessageDialog(this,
                "This transfer cannot be updated.\nCurrent status: "
                + currentStatus);
            return;
        }

        JComboBox<String> cmbStatus = new JComboBox<>(statuses);

        int choice = JOptionPane.showConfirmDialog(
            this,
            new Object[]{
                "Transfer No: " + transferNo,
                "Current Status: " + currentStatus,
                "Select New Status:",
                cmbStatus
            },
            "Update Transfer Status",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (choice != JOptionPane.OK_OPTION) {
            return;
        }

        String newStatus = cmbStatus.getSelectedItem().toString();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Change status from " + currentStatus +
            " to " + newStatus + "?",
            "Confirm Status Update",
            JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            transferService.updateStatus(transferNo,currentStatus,newStatus);
            JOptionPane.showMessageDialog(this,"Transfer status updated successfully!\nNew Status: "+newStatus);
            loadStockTransfers(); loadDraftTransfers(); loadPendingTransfers(); loadApprovedTransfers();
            loadInTransitTransfers(); loadRejectedTransfers(); loadCompletedTransfers();
        } catch (SQLException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,"Error updating status: "+e.getMessage(),"Transfer",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
    
    int selectedRow = tblStockTransfers.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this,
            "Please select a stock transfer to delete.");
        return;
    }

    int modelRow =
        tblStockTransfers.convertRowIndexToModel(selectedRow);

    String transferNo = tblStockTransfers.getModel()
        .getValueAt(modelRow, 0).toString();

    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to delete transfer "
        + transferNo + "?\nThis action cannot be undone.",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        transferService.delete(transferNo);
        JOptionPane.showMessageDialog(this,"Stock transfer "+transferNo+" deleted successfully!");
        loadStockTransfers(); loadDraftTransfers(); loadPendingTransfers(); loadApprovedTransfers();
        loadInTransitTransfers(); loadRejectedTransfers(); loadCompletedTransfers();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,"Error deleting transfer: "+e.getMessage(),"Database Error",JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
    int selectedRow = tblStockTransfers.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this,
            "Please select a stock transfer first.");
        return;
    }

    int modelRow =
        tblStockTransfers.convertRowIndexToModel(selectedRow);

    String transferNo = tblStockTransfers.getModel()
        .getValueAt(modelRow, 0).toString();

    showStockTransferPreview(transferNo);
    }//GEN-LAST:event_jButton7ActionPerformed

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
        NavigationHelper.navigate(this, new StockAdjustmentFrame());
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
        java.awt.EventQueue.invokeLater(() -> new StockTransfer().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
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
    private javax.swing.JPanel datetimePanel;
    private javax.swing.JButton editDraft;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTabbedPane jTabbedPane1;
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
    private javax.swing.JTable tblApprovedTransfers;
    private javax.swing.JTable tblCompletedTransfers;
    private javax.swing.JTable tblDraftTransfers;
    private javax.swing.JTable tblInTransitTransfers;
    private javax.swing.JTable tblPendingTransfers;
    private javax.swing.JTable tblRejectedTransfers;
    private javax.swing.JTable tblStockTransfers;
    private javax.swing.JTable tblmovements;
    // End of variables declaration//GEN-END:variables
}

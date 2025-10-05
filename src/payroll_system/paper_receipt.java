/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package payroll_system;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import javax.swing.table.DefaultTableModel;

public class paper_receipt extends javax.swing.JFrame {

    private Frame frame;
    public paper_receipt() {
        initComponents();
        this.frame = frame;
        
        setSize(369, 690);
        setLocationRelativeTo(null);
        receipt_deets();
    }
    
    
    
    
    public void receipt_deets() {
    jScrollPane1.setBorder(null);
    table.setShowGrid(false);
    table.setBorder(null);

    Random random_num = new Random();

    int batch_nums = 200000000 + random_num.nextInt(1000000000 - 200000000); 
    int trace_nums = 200000 + random_num.nextInt(3000000 - 200000); 
    int reference = 20000000 + random_num.nextInt(4000000 - 3000000);
    LocalDateTime now = LocalDateTime.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    String formattedDateTime = now.format(formatter);
    
    batch_num.setText("BATCH NO                              " + batch_nums);
    trace_num.setText("TRACE NO                              " + trace_nums);
    DATE_TIME.setText("DATE/TIME                             " + formattedDateTime);
    referential.setText("REFERENCE ID                      " + reference);
    
    DefaultTableModel model = new DefaultTableModel();
    String[] column = {"ID", "Name", "Salary", "Deduction", "Net"};
        model = new DefaultTableModel(column, 0);

        for (Slip_receipt o : Slip_receipt.slip) {
            Object[] row1 = {o.ID, o.Name, o.Salary, o.Deduction, o.Net};
            model.addRow(row1);
        }

       table.setModel(model);
       table.setVisible(true);
       
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        foot_mess6 = new javax.swing.JLabel();
        foot_message2 = new javax.swing.JLabel();
        foot_message = new javax.swing.JLabel();
        referential = new javax.swing.JLabel();
        DATE_TIME = new javax.swing.JLabel();
        trace_num = new javax.swing.JLabel();
        batch_num = new javax.swing.JLabel();
        SN = new javax.swing.JLabel();
        place_name = new javax.swing.JLabel();
        random_num = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(java.awt.Color.white);
        jPanel2.setLayout(null);

        jLabel2.setBackground(java.awt.Color.black);
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("PAYROLLER SLIP");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(90, 0, 190, 50);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("--------------------------------------------------------------------------------");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(0, 120, 370, 20);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("--------------------------------------------------------------------------------");
        jPanel2.add(jLabel3);
        jLabel3.setBounds(0, 470, 390, 20);

        jLabel4.setText("EMPLOYEE  SLIP - PAYROLLER");
        jPanel2.add(jLabel4);
        jLabel4.setBounds(15, 58, 190, 16);

        foot_mess6.setText("***EMPLOYEE COPY***");
        jPanel2.add(foot_mess6);
        foot_mess6.setBounds(110, 540, 130, 16);

        foot_message2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        foot_message2.setText("PIN VERIFIED");
        jPanel2.add(foot_message2);
        foot_message2.setBounds(135, 520, 100, 20);

        foot_message.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        foot_message.setText("NO SIGNATURE REQUIRED ");
        jPanel2.add(foot_message);
        foot_message.setBounds(90, 500, 180, 20);

        referential.setText("REFERENTIAL NO ");
        jPanel2.add(referential);
        referential.setBounds(10, 210, 230, 16);

        DATE_TIME.setText("DATE/TIME           ");
        jPanel2.add(DATE_TIME);
        DATE_TIME.setBounds(10, 190, 270, 16);

        trace_num.setText("TRACE NO             ");
        jPanel2.add(trace_num);
        trace_num.setBounds(10, 170, 230, 16);

        batch_num.setText("BATCH NO            ");
        jPanel2.add(batch_num);
        batch_num.setBounds(10, 150, 230, 16);

        SN.setText("SN : 017258182 -28261");
        jPanel2.add(SN);
        SN.setBounds(15, 110, 230, 16);

        place_name.setText("NATIONAL UNIVERSITY - MALL OF ASIA ");
        jPanel2.add(place_name);
        place_name.setBounds(15, 90, 230, 16);

        random_num.setText("091729 - 9281");
        jPanel2.add(random_num);
        random_num.setBounds(15, 73, 162, 16);

        table.setBackground(java.awt.Color.white);
        table.setForeground(java.awt.Color.black);
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ITEM", "QUANTITY", "PRICE"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setRowHeight(40);
        jScrollPane1.setViewportView(table);
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setResizable(false);
            table.getColumnModel().getColumn(1).setResizable(false);
            table.getColumnModel().getColumn(2).setResizable(false);
        }

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(10, 240, 335, 220);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 369, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
            java.util.logging.Logger.getLogger(paper_receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(paper_receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(paper_receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(paper_receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel DATE_TIME;
    private javax.swing.JLabel SN;
    private javax.swing.JLabel batch_num;
    private javax.swing.JLabel foot_mess6;
    private javax.swing.JLabel foot_message;
    private javax.swing.JLabel foot_message2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel place_name;
    private javax.swing.JLabel random_num;
    private javax.swing.JLabel referential;
    private javax.swing.JTable table;
    private javax.swing.JLabel trace_num;
    // End of variables declaration//GEN-END:variables
}

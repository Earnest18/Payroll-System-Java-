/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package payroll_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Employees extends javax.swing.JPanel {
    public static int NH_count = 0;
    public String date;
    private Frame frame;
    DefaultTableModel model;
    public Employees(Frame frame) {
        initComponents();
        
        this.frame = frame;
        
        user();
        NH();
    }
    
    private void update() {
         
        String[] columns = {"ID", "Name", "Firstname", "Birthday", "Gender", "Address", "Role", "Salary", "Hired"};
        model = new DefaultTableModel(columns, 0);
        table.setModel(model);  
        
        String url = "jdbc:mysql://localhost:3306/payroller"; 
        String user = "root"; 
        String password = ""; 

        try {
            java.sql.Connection conn = DriverManager.getConnection(url, user, password);
            String query = "SELECT * FROM payroller_infos"; 
            java.sql.Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Object[] row = {
                    rs.getString("ID"),
                    rs.getString("Name"),
                    rs.getString("Firstname"),
                    rs.getString("Birthday"),
                    rs.getString("Gender"),
                    rs.getString("Address"),
                    rs.getString("Role"),
                    rs.getDouble("Salary"),
                    rs.getString("Hired")
                    
                };
                model.addRow(row);
                
                JOptionPane.showMessageDialog(null, "Table refreshed successfully");
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }
    
    public void NH() {
        
    
    int dateColumnIndex = 8;
    
    DefaultTableModel model = (DefaultTableModel) table.getModel();        
    DefaultTableModel newHireModel = (DefaultTableModel) new_HIRED.getModel(); 

    if (table.getColumnCount() <= dateColumnIndex) {
        System.out.println("Error: Column index " + dateColumnIndex + " is out of bounds.");
        return;
    }

    String today = java.time.LocalDate.now().toString(); 

    for (int i = 0; i < table.getRowCount(); i++) {
        Object value = table.getValueAt(i, dateColumnIndex);
        String hireDate = (value != null) ? value.toString() : "";
        
        if (hireDate.equals(today)) {
            Vector<Object> rowData = new Vector<>();
            for (int j = 0; j < table.getColumnCount(); j++) {
                rowData.add(table.getValueAt(i, j));
            }
            newHireModel.addRow(rowData);
            System.out.print("NEW TOTAL HIRED : " + newHireModel.getRowCount());
        }
    }
    
    try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");

    String sql = "INSERT INTO Dashboard_infos (`New_Hired`) VALUES (?)";
    PreparedStatement stmt = conn.prepareStatement(sql);

    stmt.setInt(1, newHireModel.getRowCount()); 

    int rows = stmt.executeUpdate();
    System.out.println("Rows inserted: " + rows);

    stmt.close();
    conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
   
    System.out.println("\nNew hires added to the newHireTable.");
}
   
     private void user() {
         
        String[] columns = {"ID", "Name", "Firstname", "Birthday", "Gender", "Address", "Role", "Salary", "Hired"};
        model = new DefaultTableModel(columns, 0);
        table.setModel(model);  
        
        String url = "jdbc:mysql://localhost:3306/payroller"; 
        String user = "root"; 
        String password = ""; 

        try {
            java.sql.Connection conn = DriverManager.getConnection(url, user, password);
            String query = "SELECT * FROM payroller_infos"; 
            java.sql.Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Object[] row = {
                    rs.getString("ID"),
                    rs.getString("Name"),
                    rs.getString("Firstname"),
                    rs.getString("Birthday"),
                    rs.getString("Gender"),
                    rs.getString("Address"),
                    rs.getString("Role"),
                    rs.getDouble("Salary"),
                    rs.getString("Hired")
                };
                model.addRow(row);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        delete = new javax.swing.JButton();
        update = new javax.swing.JButton();
        dashboard = new javax.swing.JButton();
        deduction = new javax.swing.JButton();
        register1 = new javax.swing.JButton();
        register = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        exit = new javax.swing.JButton();
        positions = new javax.swing.JButton();
        payroll = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        new_HIRED = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        home = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        delete.setBorderPainted(false);
        delete.setContentAreaFilled(false);
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        add(delete);
        delete.setBounds(340, 140, 50, 40);

        update.setBorderPainted(false);
        update.setContentAreaFilled(false);
        update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateActionPerformed(evt);
            }
        });
        add(update);
        update.setBounds(290, 140, 40, 40);

        dashboard.setBorderPainted(false);
        dashboard.setContentAreaFilled(false);
        dashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboardActionPerformed(evt);
            }
        });
        add(dashboard);
        dashboard.setBounds(40, 180, 130, 50);

        deduction.setBorderPainted(false);
        deduction.setContentAreaFilled(false);
        deduction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deductionActionPerformed(evt);
            }
        });
        add(deduction);
        deduction.setBounds(40, 230, 130, 50);

        register1.setBorderPainted(false);
        register1.setContentAreaFilled(false);
        register1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register1ActionPerformed(evt);
            }
        });
        add(register1);
        register1.setBounds(240, 140, 40, 40);

        register.setBorderPainted(false);
        register.setContentAreaFilled(false);
        register.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerActionPerformed(evt);
            }
        });
        add(register);
        register.setBounds(40, 290, 120, 30);

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        table.setRowHeight(40);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        table.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tableKeyPressed(evt);
            }
        });
        jScrollPane1.setViewportView(table);

        add(jScrollPane1);
        jScrollPane1.setBounds(230, 190, 670, 460);

        exit.setBorderPainted(false);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        add(exit);
        exit.setBounds(40, 610, 110, 40);

        positions.setBorderPainted(false);
        positions.setContentAreaFilled(false);
        positions.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                positionsActionPerformed(evt);
            }
        });
        add(positions);
        positions.setBounds(40, 410, 130, 50);

        payroll.setBorderPainted(false);
        payroll.setContentAreaFilled(false);
        payroll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payrollActionPerformed(evt);
            }
        });
        add(payroll);
        payroll.setBounds(40, 460, 130, 50);

        new_HIRED.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Firstname"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        new_HIRED.setRowHeight(40);
        jScrollPane2.setViewportView(new_HIRED);

        add(jScrollPane2);
        jScrollPane2.setBounds(910, 190, 280, 460);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(java.awt.Color.black);
        jLabel2.setText("New Hired");
        add(jLabel2);
        jLabel2.setBounds(910, 160, 100, 25);

        jPanel1.setBackground(java.awt.Color.white);
        add(jPanel1);
        jPanel1.setBounds(900, 190, 280, 470);

        home.setBorderPainted(false);
        home.setContentAreaFilled(false);
        home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeActionPerformed(evt);
            }
        });
        add(home);
        home.setBounds(30, 560, 130, 50);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/payroll_system/Backgrounds/Employees.png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardActionPerformed
        frame.setContentPane(new Dashboard(frame)); frame.revalidate();
    }//GEN-LAST:event_dashboardActionPerformed

    private void deductionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deductionActionPerformed
        frame.setContentPane(new Deduction(frame)); frame.revalidate();
    }//GEN-LAST:event_deductionActionPerformed

    private void registerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerActionPerformed
        frame.setContentPane(new Register_panel(frame));
        frame.revalidate();
    }//GEN-LAST:event_registerActionPerformed

    private void tableKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tableKeyPressed
        
    }//GEN-LAST:event_tableKeyPressed

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        int SC = table.getSelectedRow();

        if (SC != -1) {
            
          if (JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to remove User : " + table.getValueAt(SC, 2) +" ?", "",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            
            try (Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroller", "root", "");

            PreparedStatement pst = con.prepareStatement("DELETE FROM payroller_infos WHERE ID = ?")) {

            String ID = table.getValueAt(SC, 0).toString();
            System.out.print("\n\nUSER ID :" + ID);
            pst.setString(1, ID);
            pst.executeLargeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.removeRow(SC); 
            System.out.println("User removed!");
        } 
          
          try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");

    String sql = "INSERT INTO Dashboard_infos (`Terminated`) VALUES (?)";
    PreparedStatement stmt = conn.prepareStatement(sql);

    stmt.setInt(1, 1); // Example value

    int rows = stmt.executeUpdate();
    System.out.println("Rows inserted: " + rows);

    stmt.close();
    conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
          
        }
    }//GEN-LAST:event_tableMouseClicked

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed

        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            frame.setContentPane(new Login_panel(frame)); frame.revalidate();
        }
    }//GEN-LAST:event_exitActionPerformed

    private void positionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_positionsActionPerformed
        frame.setContentPane(new Positions(frame)); frame.revalidate();
    }//GEN-LAST:event_positionsActionPerformed

    private void payrollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payrollActionPerformed
        frame.setContentPane(new payroll(frame)); frame.revalidate();
    }//GEN-LAST:event_payrollActionPerformed

    private void register1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register1ActionPerformed
       frame.setContentPane(new Register_panel(frame)); frame.revalidate();
    }//GEN-LAST:event_register1ActionPerformed

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateActionPerformed
        update();
    }//GEN-LAST:event_updateActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
        
        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to delete the table?", " ", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroller", "root", "");

           String truncateSQL = "TRUNCATE TABLE payroller_infos";
            PreparedStatement stmt = conn.prepareStatement(truncateSQL);

            stmt.executeUpdate();
            System.out.println("Table truncated successfully.");
            update();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        }
        
    }//GEN-LAST:event_deleteActionPerformed

    private void homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeActionPerformed
        frame.setContentPane(new Help(frame)); frame.revalidate();
    }//GEN-LAST:event_homeActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton dashboard;
    private javax.swing.JButton deduction;
    private javax.swing.JButton delete;
    private javax.swing.JButton exit;
    private javax.swing.JButton home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable new_HIRED;
    private javax.swing.JButton payroll;
    private javax.swing.JButton positions;
    private javax.swing.JButton register;
    private javax.swing.JButton register1;
    private javax.swing.JTable table;
    private javax.swing.JButton update;
    // End of variables declaration//GEN-END:variables
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package payroll_system;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.Timer;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class payroll extends javax.swing.JPanel {

    private Frame frame;
    DefaultTableModel model;
    HashMap<String, Double> role_salary = new HashMap<>();
    
    
    public payroll(Frame frame) {
        initComponents();
        this.frame = frame;
        loadData();
        
       table.setDefaultRenderer(Object.class, new OT());
        
    }
    
    private void update() {
         
        String[] columns = {"Name", "ID", "Salary", "Deductions", "Net"};
        model = new DefaultTableModel(columns, 0);
        table.setModel(model); 
        
        String url = "jdbc:mysql://localhost:3306/payroller"; 
        String user = "root"; 
        String password = ""; 

        try {
            java.sql.Connection conn = DriverManager.getConnection(url, user, password);
            String query = "SELECT * FROM payroll"; 
            java.sql.Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Object[] row = {
                    rs.getString("Employee"),
                    rs.getString("ID"),
                    rs.getString("Gross"),
                    rs.getString("Deductions"),
                    rs.getString("Net"),
                    
                    
                };
                model.addRow(row);
                
                this.revalidate();
                frame.revalidate();
                table.revalidate();
                
                
            }
            JOptionPane.showMessageDialog(null, "Table refreshed successfully");
            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }
    
    public double amount = 0.0;
    private void loadData() {
    String[] columns = {"Name", "ID", "Salary", "Deductions", "Net"};
    model = new DefaultTableModel(columns, 0);
    table.setModel(model);

    try {
        
        java.sql.Connection connDeduction = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");
        java.sql.Statement stmtDeduction = connDeduction.createStatement();
        java.sql.ResultSet rsDeduction = stmtDeduction.executeQuery("SELECT SUM(Amount) AS TotalAmount FROM deductions");

              if (rsDeduction.next()) {
                amount = rsDeduction.getDouble("TotalAmount");
               }

        rsDeduction.close();
        stmtDeduction.close();
        connDeduction.close();

        java.sql.Connection connEmployee = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");
        java.sql.Statement stmtEmployee = connEmployee.createStatement();

        java.sql.Statement clearStmt = connEmployee.createStatement();
        clearStmt.executeUpdate("TRUNCATE TABLE payroll");
        clearStmt.close();

        java.sql.ResultSet rsEmployee = stmtEmployee.executeQuery("SELECT ID, Firstname, Name, Role, Salary FROM payroller_infos");

        java.sql.PreparedStatement insertStmt = connEmployee.prepareStatement(
            "INSERT INTO payroll (Employee, ID, Gross, Deductions, Net) VALUES (?, ?, ?, ?, ?)");

        while (rsEmployee.next()) {
            String id = rsEmployee.getString("ID");
            String firstname = rsEmployee.getString("Firstname").trim();
            String lastname = rsEmployee.getString("Name").trim();
            String role = rsEmployee.getString("Role").trim().toLowerCase();
            double salary = rsEmployee.getDouble("Salary");

            String employeeName = firstname + " " + lastname;
            double gross = salary;
            double deduction = amount;
            double net = gross - deduction;

            insertStmt.setString(1, employeeName);
            insertStmt.setString(2, id);
            insertStmt.setDouble(3, gross);
            insertStmt.setDouble(4, deduction);
            insertStmt.setDouble(5, net);
            insertStmt.executeUpdate();

            Object[] row = {employeeName, id, gross, deduction, net};
            model.addRow(row);

            System.out.println("Inserted: " + employeeName + " | Gross: " + gross + " | Deduction: " + deduction + " | Net: " + net);
        }

        rsEmployee.close();
        stmtEmployee.close();
        insertStmt.close();
        connEmployee.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dashboard = new javax.swing.JButton();
        register = new javax.swing.JButton();
        exit = new javax.swing.JButton();
        register1 = new javax.swing.JButton();
        positions = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        deduction = new javax.swing.JButton();
        employees = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        refreshed = new javax.swing.JButton();
        home = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        dashboard.setBorderPainted(false);
        dashboard.setContentAreaFilled(false);
        dashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboardActionPerformed(evt);
            }
        });
        add(dashboard);
        dashboard.setBounds(40, 180, 130, 50);

        register.setBorderPainted(false);
        register.setContentAreaFilled(false);
        register.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerActionPerformed(evt);
            }
        });
        add(register);
        register.setBounds(40, 290, 120, 30);

        exit.setBorderPainted(false);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        add(exit);
        exit.setBounds(40, 610, 110, 40);

        register1.setBorderPainted(false);
        register1.setContentAreaFilled(false);
        register1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register1ActionPerformed(evt);
            }
        });
        add(register1);
        register1.setBounds(40, 290, 120, 30);

        positions.setBorderPainted(false);
        positions.setContentAreaFilled(false);
        positions.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                positionsActionPerformed(evt);
            }
        });
        add(positions);
        positions.setBounds(40, 410, 130, 50);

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
        table.setRowHeight(30);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);

        add(jScrollPane1);
        jScrollPane1.setBounds(240, 190, 930, 460);

        deduction.setBorderPainted(false);
        deduction.setContentAreaFilled(false);
        deduction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deductionActionPerformed(evt);
            }
        });
        add(deduction);
        deduction.setBounds(40, 230, 130, 50);

        employees.setBorderPainted(false);
        employees.setContentAreaFilled(false);
        employees.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employeesActionPerformed(evt);
            }
        });
        add(employees);
        employees.setBounds(40, 330, 130, 50);

        delete.setBorderPainted(false);
        delete.setContentAreaFilled(false);
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        add(delete);
        delete.setBounds(340, 140, 50, 40);

        refreshed.setBorderPainted(false);
        refreshed.setContentAreaFilled(false);
        refreshed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshedActionPerformed(evt);
            }
        });
        add(refreshed);
        refreshed.setBounds(290, 140, 40, 40);

        home.setBorderPainted(false);
        home.setContentAreaFilled(false);
        home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeActionPerformed(evt);
            }
        });
        add(home);
        home.setBounds(30, 560, 130, 50);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/payroll_system/Backgrounds/Payroll.png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardActionPerformed
        frame.setContentPane(new Dashboard(frame)); frame.revalidate();
    }//GEN-LAST:event_dashboardActionPerformed

    private void registerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerActionPerformed
        frame.setContentPane(new Register_panel(frame));
        frame.revalidate();
    }//GEN-LAST:event_registerActionPerformed

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed

        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            frame.setContentPane(new Login_panel(frame)); frame.revalidate();
        }
    }//GEN-LAST:event_exitActionPerformed

    private void register1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register1ActionPerformed
        frame.setContentPane(new Register_panel(frame));
        frame.revalidate();
    }//GEN-LAST:event_register1ActionPerformed

    private void positionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_positionsActionPerformed
        frame.setContentPane(new Positions(frame)); frame.revalidate();
    }//GEN-LAST:event_positionsActionPerformed

    private void deductionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deductionActionPerformed
        frame.setContentPane(new Deduction(frame)); frame.revalidate();
    }//GEN-LAST:event_deductionActionPerformed

    private void employeesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employeesActionPerformed
        frame.setContentPane(new Employees(frame)); frame.revalidate();
    }//GEN-LAST:event_employeesActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
        
        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to delete table? ", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroller", "root", "");

            String truncateSQL = "TRUNCATE TABLE payroll";
            java.sql.PreparedStatement stmt = conn.prepareStatement(truncateSQL);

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

    private void refreshedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshedActionPerformed
        update();
    }//GEN-LAST:event_refreshedActionPerformed

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
         Object[] options = {"Overtime", "Leave", "Print", "Remove"};

        int choice = JOptionPane.showOptionDialog(
        null,
        "Please choose action",
        "Clarification",
        JOptionPane.YES_NO_CANCEL_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        options,
        options[0]
    );
        
        int SC = table.getSelectedRow();
        
        if (SC != -1){
        
        if (choice == JOptionPane.YES_OPTION){ //overtime
        OT.cell.add(SC); // 
        table.repaint();
        JOptionPane.showMessageDialog(null, "Overtime");
            
        double value = Double.parseDouble(table.getValueAt(SC, 2).toString());
        System.out.println("Amount: " + value);

        double y = value + 500;
        System.out.println("New Amount: " + y);

        table.setValueAt(String.format("%.2f", y), SC, 2);

        String employeeID = table.getValueAt(SC, 1).toString();

        try {
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        java.sql.Connection conn = java.sql.DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/payroller", "root", "");

        String updateSQL = "UPDATE payroller_infos SET Salary = ? WHERE ID = ?";
        java.sql.PreparedStatement stmt = conn.prepareStatement(updateSQL);
        stmt.setDouble(1, y);             // New Gross value
        stmt.setString(2, employeeID);    // Employee ID (as String)

        int rowsAffected = stmt.executeUpdate();
        System.out.println("Database updated. Rows affected: " + rowsAffected);
        
        update(); 
        stmt.close();
        conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        } 
        
        try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");

    String sql = "INSERT INTO Dashboard_infos (`OT`) VALUES (?)";
    PreparedStatement stmt = conn.prepareStatement(sql);

    stmt.setInt(1, 1); 

    int rows = stmt.executeUpdate();
    System.out.println("Rows inserted: " + rows);

    stmt.close();
    conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        } else if (choice == JOptionPane.NO_OPTION){ //leave
            
         
         JOptionPane.showMessageDialog(null, "Leave");
            
         double value = Double.parseDouble(table.getValueAt(SC, 2).toString());
         System.out.println("Amount: " + value);

         double y = value - 500;
         System.out.println("New Amount: " + y);
         table.setValueAt(String.format("%.2f", y), SC, 2);

        String employeeID = table.getValueAt(SC, 1).toString();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            java.sql.Connection conn = java.sql.DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/payroller", "root", "");

            String updateSQL = "UPDATE payroller_infos SET Salary = ? WHERE ID = ?";
            java.sql.PreparedStatement stmt = conn.prepareStatement(updateSQL);
            
            stmt.setDouble(1, y);
            stmt.setString(2, employeeID);

            int rowsAffected = stmt.executeUpdate();
            System.out.println("Updated rows: " + rowsAffected);

            update(); 
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");

    String sql = "INSERT INTO Dashboard_infos (`Leave`) VALUES (?)";
    PreparedStatement stmt = conn.prepareStatement(sql);

    stmt.setInt(1, 1); 

    int rows = stmt.executeUpdate();
    System.out.println("Rows inserted: " + rows);

    stmt.close();
    conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
          
        } else if (choice == JOptionPane.CANCEL_OPTION){ //receipt
            
            JOptionPane.showMessageDialog(null, "Print");
            //add receipt
            
            String id = table.getValueAt(SC, 1).toString();
            String name = table.getValueAt(SC, 0).toString();
            String salary = table.getValueAt(SC, 2).toString();
            String deduct = table.getValueAt(SC,3).toString();
            String net = table.getValueAt(SC, 4).toString();
            
            Slip_receipt.slip.add(new Slip_receipt(id, name, salary, deduct, net));
            
            if (Slip_receipt.slip != null && Slip_receipt.slip.isEmpty()){
            JOptionPane.showMessageDialog(null, "No Recent Record");
            
        } else {
        
        if (JOptionPane.showConfirmDialog(null,
                "Are you sure you want to print slip?", 
                "", JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION)
        {
                  
            paper_receipt receipt = new paper_receipt();
           
            Timer showTimer = new Timer(0, (ActionEvent e) -> {
                receipt.setVisible(true); 
                System.out.println("RECEIPT OPEN");

                Timer hideTimer = new Timer(5000, (ActionEvent ev) -> {
                    receipt.setVisible(false);
                    System.out.println("RECEIPT CLOSE");
                    Slip_receipt.slip.clear();
                });
                hideTimer.setRepeats(false);
                hideTimer.start();
            });
            showTimer.setRepeats(false);
            showTimer.start();
        }
        }
            
        } else {
            
            JOptionPane.showMessageDialog(null, "Removed");
            
            try (Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroller", "root", "");

            PreparedStatement pst = con.prepareStatement("DELETE FROM payroller_infos WHERE ID = ?")) {

            String ID = table.getValueAt(SC, 1).toString();
            System.out.print("\n\nUSER ID :" + ID);
            pst.setString(1, ID);
            
            int affectedRows = pst.executeUpdate();

            if (affectedRows > 0) {
                model.removeRow(SC);
                
            } else {
                JOptionPane.showMessageDialog(null, "Failed to delete from database.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
    
    model.removeRow(SC);
    System.out.println("Item Removed Successfully!");
      
        }
        
        }

    }//GEN-LAST:event_tableMouseClicked

    private void homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeActionPerformed
        frame.setContentPane(new Help(frame)); frame.revalidate();
    }//GEN-LAST:event_homeActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton dashboard;
    private javax.swing.JButton deduction;
    private javax.swing.JButton delete;
    private javax.swing.JButton employees;
    private javax.swing.JButton exit;
    private javax.swing.JButton home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton positions;
    private javax.swing.JButton refreshed;
    private javax.swing.JButton register;
    private javax.swing.JButton register1;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}

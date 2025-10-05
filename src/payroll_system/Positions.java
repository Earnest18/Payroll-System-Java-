/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package payroll_system;

import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;


public class Positions extends javax.swing.JPanel {
    DefaultTableModel model;
    private Frame frame;
    public Positions(Frame frame) {
        initComponents();
        
        this.frame = frame;
        roles();
    }
    
    private void update() {
         
        String[] columns = {"Roles"};
        model = new DefaultTableModel(columns, 0);
        table.setModel(model);  
        
        String url = "jdbc:mysql://localhost:3306/payroller"; 
        String user = "root"; 
        String password = ""; 

        try {
            java.sql.Connection conn = DriverManager.getConnection(url, user, password);
            String query = "SELECT * FROM roles"; 
            java.sql.Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Object[] row = {
                    rs.getString("Role"),
                    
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
    
    public void loadRoles() {
    DefaultTableModel model = (DefaultTableModel) table.getModel();
    model.setRowCount(0); // Clear existing rows

    try {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");
        java.sql.Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM roles");

        while (rs.next()) {
            Object[] row = new Object[1]; 
            row[0] = rs.getString("Role");
            model.addRow(row);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    public void roles() {
    String query = "SELECT * FROM roles";
    DefaultTableModel model = new DefaultTableModel();

    try {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");
        java.sql.Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        java.sql.ResultSetMetaData rsmd = rs.getMetaData();

        int columnCount = rsmd.getColumnCount();

        for (int i = 1; i <= columnCount; i++) {
            model.addColumn(rsmd.getColumnName(i));
        }

        int rowCount = 0;
        while (rs.next()) {
            Object[] row = new Object[columnCount];
            for (int i = 1; i <= columnCount; i++) {
                row[i - 1] = rs.getObject(i);
            }
            model.addRow(row);
            rowCount++;
        }

        table.setModel(model);
        table.setRowHeight(30);

        // Center-align all columns
        DefaultTableCellRenderer centerAlign = new DefaultTableCellRenderer();
        centerAlign.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerAlign);
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
    }
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        dashboard = new javax.swing.JButton();
        deduction = new javax.swing.JButton();
        register = new javax.swing.JButton();
        employees = new javax.swing.JButton();
        positions = new javax.swing.JButton();
        roles = new javax.swing.JTextField();
        refreshed = new javax.swing.JButton();
        add = new javax.swing.JButton();
        payroll = new javax.swing.JButton();
        exit = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        payroll1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        home = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null},
                {null},
                {null},
                {null}
            },
            new String [] {
                "Roles"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(table);

        add(jScrollPane1);
        jScrollPane1.setBounds(240, 190, 930, 460);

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

        register.setBorderPainted(false);
        register.setContentAreaFilled(false);
        register.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerActionPerformed(evt);
            }
        });
        add(register);
        register.setBounds(40, 290, 120, 30);

        employees.setBorderPainted(false);
        employees.setContentAreaFilled(false);
        employees.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employeesActionPerformed(evt);
            }
        });
        add(employees);
        employees.setBounds(40, 330, 130, 50);

        positions.setBorderPainted(false);
        positions.setContentAreaFilled(false);
        positions.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                positionsActionPerformed(evt);
            }
        });
        add(positions);
        positions.setBounds(40, 410, 130, 50);

        roles.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                rolesKeyPressed(evt);
            }
        });
        add(roles);
        roles.setBounds(400, 140, 210, 40);

        refreshed.setBorderPainted(false);
        refreshed.setContentAreaFilled(false);
        refreshed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshedActionPerformed(evt);
            }
        });
        add(refreshed);
        refreshed.setBounds(290, 140, 40, 40);

        add.setBorderPainted(false);
        add.setContentAreaFilled(false);
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        add(add);
        add.setBounds(240, 140, 40, 40);

        payroll.setBorderPainted(false);
        payroll.setContentAreaFilled(false);
        payroll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payrollActionPerformed(evt);
            }
        });
        add(payroll);
        payroll.setBounds(40, 470, 130, 50);

        exit.setBorderPainted(false);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        add(exit);
        exit.setBounds(40, 610, 110, 40);

        delete.setBorderPainted(false);
        delete.setContentAreaFilled(false);
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        add(delete);
        delete.setBounds(340, 140, 50, 40);

        payroll1.setBorderPainted(false);
        payroll1.setContentAreaFilled(false);
        payroll1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payroll1ActionPerformed(evt);
            }
        });
        add(payroll1);
        payroll1.setBounds(40, 560, 130, 50);

        jLabel2.setForeground(java.awt.Color.black);
        jLabel2.setText("Add position");
        add(jLabel2);
        jLabel2.setBounds(400, 120, 80, 16);

        home.setBorderPainted(false);
        home.setContentAreaFilled(false);
        home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeActionPerformed(evt);
            }
        });
        add(home);
        home.setBounds(30, 560, 130, 50);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/payroll_system/Backgrounds/Positions.png"))); // NOI18N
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

    private void employeesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employeesActionPerformed
        frame.setContentPane(new Employees(frame)); frame.revalidate();
    }//GEN-LAST:event_employeesActionPerformed

    private void positionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_positionsActionPerformed
        frame.setContentPane(new Positions(frame)); frame.revalidate();
    }//GEN-LAST:event_positionsActionPerformed

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
        
        if (roles.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Please enter specific Role");
        } else {
        
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroller", "root", "");
        System.out.print("connection successful!");
        
        String query = "INSERT INTO roles (Role) VALUES (?)";
        PreparedStatement ps = con.prepareStatement(query);
        
        if (roles.getText().length() > 0) {
        String capitalized = roles.getText().substring(0, 1).toUpperCase() + roles.getText().substring(1).toLowerCase();
        ps.setString(1, capitalized.trim());
        }
       
        
        
        if (ps.executeUpdate() > 0){
            JOptionPane.showMessageDialog(null, "Role added successfully!");
            roles.setText(null);
            roles.requestFocus();
            frame.revalidate();
            table.updateUI();
            loadRoles();
        } else {
            
        } 
        
        ps.close();
        con.close();

}catch (ClassNotFoundException e){
    JOptionPane.showMessageDialog(null, "JDBC Driver not found");
    e.printStackTrace();
}catch(SQLIntegrityConstraintViolationException e){
    JOptionPane.showMessageDialog(null, "Account Already Exists");
    
}catch (Exception e){
    System.out.print("error!" + e.getMessage());
    e.printStackTrace();
          }
        
        }
    }//GEN-LAST:event_addActionPerformed

    private void payrollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payrollActionPerformed
        frame.setContentPane(new payroll(frame)); frame.revalidate();
    }//GEN-LAST:event_payrollActionPerformed

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed

        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            frame.setContentPane(new Login_panel(frame)); frame.revalidate();
        }
    }//GEN-LAST:event_exitActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroller", "root", "");

           String truncateSQL = "TRUNCATE TABLE roles";
            PreparedStatement stmt = conn.prepareStatement(truncateSQL);

            stmt.executeUpdate();
            System.out.println("Table truncated successfully.");
            JOptionPane.showMessageDialog(null, "Table truncated successfully.");

            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_deleteActionPerformed

    private void rolesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rolesKeyPressed
        
        
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){
          if (roles.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Please put a specific role");
        } else {add.doClick();
        }}
    }//GEN-LAST:event_rolesKeyPressed

    private void payroll1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payroll1ActionPerformed
        //frame.setContentPane(new Help(frame));
        frame.revalidate();
    }//GEN-LAST:event_payroll1ActionPerformed

    private void refreshedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshedActionPerformed
    update();
    }//GEN-LAST:event_refreshedActionPerformed

    private void homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeActionPerformed
        frame.setContentPane(new Help(frame)); frame.revalidate();
    }//GEN-LAST:event_homeActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton add;
    private javax.swing.JButton dashboard;
    private javax.swing.JButton deduction;
    private javax.swing.JButton delete;
    private javax.swing.JButton employees;
    private javax.swing.JButton exit;
    private javax.swing.JButton home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton payroll;
    private javax.swing.JButton payroll1;
    private javax.swing.JButton positions;
    private javax.swing.JButton refreshed;
    private javax.swing.JButton register;
    private javax.swing.JTextField roles;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}

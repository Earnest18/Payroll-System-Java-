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
import javax.swing.table.DefaultTableModel;


public class Deduction extends javax.swing.JPanel {

    private Frame frame;
    public DefaultTableModel model;
    public Deduction(Frame frame) {
        initComponents();
        
        this.frame = frame;
        
        update();
        
    }
   
    
    private void update() {
         
        String[] columns = {"Role", "Amount"};
        model = new DefaultTableModel(columns, 0);
        table.setModel(model);  
        
        String url = "jdbc:mysql://localhost:3306/payroller"; 
        String user = "root"; 
        String password = ""; 

        try {
            java.sql.Connection conn = DriverManager.getConnection(url, user, password);
            String query = "SELECT * FROM deductions"; 
            java.sql.Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Object[] row = {
                    rs.getString("Role"),
                    rs.getString("Amount"),
                    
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

        dashboard = new javax.swing.JButton();
        exit = new javax.swing.JButton();
        register = new javax.swing.JButton();
        Amount = new javax.swing.JTextField();
        delete = new javax.swing.JButton();
        Add = new javax.swing.JButton();
        refreshed = new javax.swing.JButton();
        role = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        employees = new javax.swing.JButton();
        positions = new javax.swing.JButton();
        payroll = new javax.swing.JButton();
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

        exit.setBorderPainted(false);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        add(exit);
        exit.setBounds(40, 610, 110, 40);

        register.setBorderPainted(false);
        register.setContentAreaFilled(false);
        register.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerActionPerformed(evt);
            }
        });
        add(register);
        register.setBounds(40, 290, 120, 30);

        Amount.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AmountKeyPressed(evt);
            }
        });
        add(Amount);
        Amount.setBounds(450, 142, 190, 40);

        delete.setBorderPainted(false);
        delete.setContentAreaFilled(false);
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        add(delete);
        delete.setBounds(780, 140, 40, 40);

        Add.setBorderPainted(false);
        Add.setContentAreaFilled(false);
        Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddActionPerformed(evt);
            }
        });
        add(Add);
        Add.setBounds(660, 140, 50, 40);

        refreshed.setBorderPainted(false);
        refreshed.setContentAreaFilled(false);
        refreshed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshedActionPerformed(evt);
            }
        });
        add(refreshed);
        refreshed.setBounds(720, 140, 40, 40);

        role.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SSS", "Pag-Ibig", "PhilHealth", "Loan ", "Tax" }));
        add(role);
        role.setBounds(240, 143, 188, 37);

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
        jScrollPane1.setViewportView(table);

        add(jScrollPane1);
        jScrollPane1.setBounds(240, 190, 930, 460);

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

        payroll.setBorderPainted(false);
        payroll.setContentAreaFilled(false);
        payroll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payrollActionPerformed(evt);
            }
        });
        add(payroll);
        payroll.setBounds(40, 460, 130, 50);

        home.setBorderPainted(false);
        home.setContentAreaFilled(false);
        home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeActionPerformed(evt);
            }
        });
        add(home);
        home.setBounds(30, 560, 130, 50);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/payroll_system/Backgrounds/Deduction.png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardActionPerformed
        frame.setContentPane(new Dashboard(frame)); frame.revalidate();
    }//GEN-LAST:event_dashboardActionPerformed

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed

        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            frame.setContentPane(new Login_panel(frame)); frame.revalidate();
        }
    }//GEN-LAST:event_exitActionPerformed

    private void registerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerActionPerformed
        frame.setContentPane(new Register_panel(frame));
        frame.revalidate();
    }//GEN-LAST:event_registerActionPerformed

    private void AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddActionPerformed
      
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroller", "root", "");
        System.out.print("connection successful!");
        
        String query = "INSERT INTO deductions (Role, Amount) VALUES (?,?)";
        PreparedStatement ps = con.prepareStatement(query);
       
        /*
        if (role.getSelectedItem().length() > 0) {
        String capitalized = Type.getText().substring(0, 1).toUpperCase() + Type.getText().substring(1).toLowerCase();
        ps.setString(1, capitalized.trim());
        }
        */
        
        ps.setString(1, role.getSelectedItem().toString());
        ps.setDouble(2, Double.parseDouble(Amount.getText()));
        
        if (ps.executeUpdate() > 0){
            JOptionPane.showMessageDialog(null, "Role added successfully!");
            Amount.setText(null);
            role.setSelectedIndex(0);
                update();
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
        
        
    }//GEN-LAST:event_AddActionPerformed

    private void employeesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employeesActionPerformed
        frame.setContentPane(new Employees(frame)); frame.revalidate();
    }//GEN-LAST:event_employeesActionPerformed

    private void positionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_positionsActionPerformed
        frame.setContentPane(new Positions(frame)); frame.revalidate();
    }//GEN-LAST:event_positionsActionPerformed

    private void payrollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payrollActionPerformed
        frame.setContentPane(new payroll(frame)); frame.revalidate();
    }//GEN-LAST:event_payrollActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
        
        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to delete the table?", " ", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroller", "root", "");

           String truncateSQL = "TRUNCATE TABLE deductions";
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

    private void AmountKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AmountKeyPressed
        
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){
            
            if (Amount.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Please speicy salary amount");
            } else {
                Add.doClick();
            }
        }
    }//GEN-LAST:event_AmountKeyPressed

    private void refreshedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshedActionPerformed
        update();
    }//GEN-LAST:event_refreshedActionPerformed

    private void homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeActionPerformed
        frame.setContentPane(new Help(frame)); frame.revalidate();
    }//GEN-LAST:event_homeActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add;
    private javax.swing.JTextField Amount;
    private javax.swing.JButton dashboard;
    private javax.swing.JButton delete;
    private javax.swing.JButton employees;
    private javax.swing.JButton exit;
    private javax.swing.JButton home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton payroll;
    private javax.swing.JButton positions;
    private javax.swing.JButton refreshed;
    private javax.swing.JButton register;
    private javax.swing.JComboBox<String> role;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}

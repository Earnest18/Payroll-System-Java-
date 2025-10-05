/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package payroll_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class Dashboard extends javax.swing.JPanel {

    private Frame frame;
    int rowCount = 0;
    public Dashboard(Frame frame) {
        initComponents();
        
        this.frame = frame;
        RowCount();
        NH();
    }
    
    private void NH(){
        new_hires.setText(String.valueOf(Employees.NH_count));
        
        //terminated employees
        
       try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");

    // Use backticks if 'Terminated' is a reserved word or contains special characters
    String sql = "SELECT SUM(`Terminated`) AS total_terminated FROM Dashboard_infos";
    PreparedStatement stmt = conn.prepareStatement(sql);
    ResultSet rs = stmt.executeQuery();

    if (rs.next()) {
        int totalTerminated = rs.getInt("total_terminated");
        System.out.println("Total Terminated Employees: " + totalTerminated);
        terminated.setText(String.valueOf(totalTerminated));
    }
    
    rs.close();
    stmt.close();
    conn.close();

} catch (Exception e) {
    e.printStackTrace();
}
       
       //Leave
       try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");

    // Use backticks if 'Terminated' is a reserved word or contains special characters
    String sql = "SELECT SUM(`Leave`) AS total_terminated FROM Dashboard_infos";
    PreparedStatement stmt = conn.prepareStatement(sql);
    ResultSet rs = stmt.executeQuery();

    if (rs.next()) {
        int totalTerminated = rs.getInt("total_terminated");
        System.out.println("Total Terminated Employees: " + totalTerminated);
        leave.setText(String.valueOf(totalTerminated));
    }
    
    rs.close();
    stmt.close();
    conn.close();

} catch (Exception e) {
    e.printStackTrace();
}
       
       //Overtime
       try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");

    // Use backticks if 'Terminated' is a reserved word or contains special characters
    String sql = "SELECT SUM(`OT`) AS total_terminated FROM Dashboard_infos";
    PreparedStatement stmt = conn.prepareStatement(sql);
    ResultSet rs = stmt.executeQuery();

    if (rs.next()) {
        int totalTerminated = rs.getInt("total_terminated");
        System.out.println("Total Terminated Employees: " + totalTerminated);
        ot.setText(String.valueOf(totalTerminated));
    }
    
    rs.close();
    stmt.close();
    conn.close();

} catch (Exception e) {
    e.printStackTrace();
}
       
    //new_hired
    
       try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");

    // Use backticks if 'Terminated' is a reserved word or contains special characters
    String sql = "SELECT SUM(`New_Hired`) AS total_terminated FROM Dashboard_infos";
    PreparedStatement stmt = conn.prepareStatement(sql);
    ResultSet rs = stmt.executeQuery();

    if (rs.next()) {
        int totalTerminated = rs.getInt("total_terminated");
        System.out.println("Total Terminated Employees: " + totalTerminated);
        new_hires.setText(String.valueOf(totalTerminated));
    }
    
    rs.close();
    stmt.close();
    conn.close();

} catch (Exception e) {
    e.printStackTrace();
}
        
    }
    
    public void RowCount(){
        try {
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");
        System.out.println("Connection successful!");
        
        PreparedStatement updateStmt = con.prepareStatement("SELECT COUNT(*) FROM payroller_infos");
        ResultSet rs = updateStmt.executeQuery();
        
        if (rs.next()) {
        rowCount = rs.getInt(1); 
        System.out.println("Number of empoyees : " + rowCount);
        total_employees.setText(String.valueOf(rowCount));
            }
        rs.close();
        updateStmt.close();
        con.close();
   } catch (Exception e) {
        e.printStackTrace();
    }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        register1 = new javax.swing.JButton();
        register = new javax.swing.JButton();
        deduction = new javax.swing.JButton();
        payroll = new javax.swing.JButton();
        positions = new javax.swing.JButton();
        employees = new javax.swing.JButton();
        deduction1 = new javax.swing.JButton();
        ot = new javax.swing.JLabel();
        new_hires = new javax.swing.JLabel();
        terminated = new javax.swing.JLabel();
        leave = new javax.swing.JLabel();
        total_employees = new javax.swing.JLabel();
        home = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        register1.setBorderPainted(false);
        register1.setContentAreaFilled(false);
        register1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register1ActionPerformed(evt);
            }
        });
        add(register1);
        register1.setBounds(40, 610, 110, 40);

        register.setBorderPainted(false);
        register.setContentAreaFilled(false);
        register.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerActionPerformed(evt);
            }
        });
        add(register);
        register.setBounds(40, 290, 120, 30);

        deduction.setBorderPainted(false);
        deduction.setContentAreaFilled(false);
        deduction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deductionActionPerformed(evt);
            }
        });
        add(deduction);
        deduction.setBounds(40, 230, 130, 50);

        payroll.setBorderPainted(false);
        payroll.setContentAreaFilled(false);
        payroll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payrollActionPerformed(evt);
            }
        });
        add(payroll);
        payroll.setBounds(40, 460, 130, 50);

        positions.setBorderPainted(false);
        positions.setContentAreaFilled(false);
        positions.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                positionsActionPerformed(evt);
            }
        });
        add(positions);
        positions.setBounds(40, 410, 130, 50);

        employees.setBorderPainted(false);
        employees.setContentAreaFilled(false);
        employees.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employeesActionPerformed(evt);
            }
        });
        add(employees);
        employees.setBounds(40, 330, 130, 50);

        deduction1.setBorderPainted(false);
        deduction1.setContentAreaFilled(false);
        deduction1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deduction1ActionPerformed(evt);
            }
        });
        add(deduction1);
        deduction1.setBounds(40, 230, 130, 50);

        ot.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        ot.setForeground(java.awt.Color.white);
        ot.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ot.setText("80");
        add(ot);
        ot.setBounds(630, 580, 170, 100);

        new_hires.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        new_hires.setForeground(java.awt.Color.white);
        new_hires.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        new_hires.setText("80");
        new_hires.setToolTipText("");
        add(new_hires);
        new_hires.setBounds(960, 80, 160, 100);

        terminated.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        terminated.setForeground(java.awt.Color.white);
        terminated.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        terminated.setText("80");
        add(terminated);
        terminated.setBounds(640, 420, 150, 90);

        leave.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        leave.setForeground(java.awt.Color.white);
        leave.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        leave.setText("80");
        add(leave);
        leave.setBounds(630, 250, 170, 100);

        total_employees.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        total_employees.setForeground(java.awt.Color.white);
        total_employees.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        total_employees.setText("80");
        add(total_employees);
        total_employees.setBounds(490, 80, 160, 90);

        home.setBorderPainted(false);
        home.setContentAreaFilled(false);
        home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeActionPerformed(evt);
            }
        });
        add(home);
        home.setBounds(30, 560, 130, 50);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/payroll_system/Backgrounds/Dashboard.png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void registerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerActionPerformed
        frame.setContentPane(new Register_panel(frame));
        frame.revalidate();
    }//GEN-LAST:event_registerActionPerformed

    private void register1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register1ActionPerformed
        
        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            frame.setContentPane(new Login_panel(frame)); frame.revalidate();
        }
    }//GEN-LAST:event_register1ActionPerformed

    private void deductionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deductionActionPerformed
        frame.setContentPane(new Deduction(frame)); frame.revalidate();
    }//GEN-LAST:event_deductionActionPerformed

    private void employeesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employeesActionPerformed
        frame.setContentPane(new Employees(frame)); frame.revalidate();
    }//GEN-LAST:event_employeesActionPerformed

    private void deduction1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deduction1ActionPerformed
        frame.setContentPane(new Deduction(frame)); frame.revalidate();
    }//GEN-LAST:event_deduction1ActionPerformed

    private void positionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_positionsActionPerformed
        frame.setContentPane(new Positions(frame)); frame.revalidate();
    }//GEN-LAST:event_positionsActionPerformed

    private void payrollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payrollActionPerformed
        frame.setContentPane(new payroll(frame)); frame.revalidate();
    }//GEN-LAST:event_payrollActionPerformed

    private void homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeActionPerformed
        frame.setContentPane(new Help(frame)); frame.revalidate();
    }//GEN-LAST:event_homeActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton deduction;
    private javax.swing.JButton deduction1;
    private javax.swing.JButton employees;
    private javax.swing.JButton home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel leave;
    private javax.swing.JLabel new_hires;
    private javax.swing.JLabel ot;
    private javax.swing.JButton payroll;
    private javax.swing.JButton positions;
    private javax.swing.JButton register;
    private javax.swing.JButton register1;
    private javax.swing.JLabel terminated;
    private javax.swing.JLabel total_employees;
    // End of variables declaration//GEN-END:variables
}

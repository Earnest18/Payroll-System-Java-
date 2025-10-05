/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package payroll_system;

import javax.swing.JOptionPane;

public class Help extends javax.swing.JPanel {

    private Frame frame;
    public Help(Frame frame) {
        initComponents();
        
        this.frame = frame;
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        dashboard = new javax.swing.JButton();
        deduction = new javax.swing.JButton();
        register = new javax.swing.JButton();
        employees = new javax.swing.JButton();
        positions = new javax.swing.JButton();
        payroll = new javax.swing.JButton();
        exit = new javax.swing.JButton();

        setLayout(null);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/payroll_system/Backgrounds/Help.png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);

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

        payroll.setBorderPainted(false);
        payroll.setContentAreaFilled(false);
        payroll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payrollActionPerformed(evt);
            }
        });
        add(payroll);
        payroll.setBounds(40, 460, 130, 50);

        exit.setBorderPainted(false);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        add(exit);
        exit.setBounds(40, 610, 110, 40);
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

    private void payrollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payrollActionPerformed
        frame.setContentPane(new payroll(frame)); frame.revalidate();
    }//GEN-LAST:event_payrollActionPerformed

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed

        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            frame.setContentPane(new Login_panel(frame)); frame.revalidate();
        }
    }//GEN-LAST:event_exitActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton dashboard;
    private javax.swing.JButton deduction;
    private javax.swing.JButton employees;
    private javax.swing.JButton exit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton payroll;
    private javax.swing.JButton positions;
    private javax.swing.JButton register;
    // End of variables declaration//GEN-END:variables
}

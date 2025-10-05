/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package payroll_system;

import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import payroll_system.Dashboard;

public class Login_panel extends javax.swing.JPanel {

    private Frame frame;
    public int attempt = 3;
    public Login_panel(Frame frame) {
        initComponents();
        limit();
        username.requestFocusInWindow();
        this.frame = frame;
    }
    
    public void limit(){
       username.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
    if (str == null) return;
    if (getLength() + str.length() <= 500 ) {
        if (str.matches("^[A-Za-z\\s]+$")) { 
            super.insertString(offs, str, a);
        } else {
            JOptionPane.showMessageDialog(null, "Name cannot contain numbers or special characters.");
            username.setText(null); 
        }
    } else {
        JOptionPane.showMessageDialog(null, "Maximum characters reached!");
    }
            
            }
 });
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        password = new javax.swing.JTextField();
        username = new javax.swing.JTextField();
        Clear = new javax.swing.JButton();
        Login = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        password.setBackground(java.awt.Color.white);
        password.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        password.setBorder(null);
        password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordActionPerformed(evt);
            }
        });
        password.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                passwordKeyPressed(evt);
            }
        });
        add(password);
        password.setBounds(420, 310, 360, 40);

        username.setBackground(java.awt.Color.white);
        username.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        username.setBorder(null);
        username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernameActionPerformed(evt);
            }
        });
        username.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                usernameKeyPressed(evt);
            }
        });
        add(username);
        username.setBounds(420, 220, 360, 40);

        Clear.setBorderPainted(false);
        Clear.setContentAreaFilled(false);
        Clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearActionPerformed(evt);
            }
        });
        add(Clear);
        Clear.setBounds(600, 370, 190, 60);

        Login.setBorderPainted(false);
        Login.setContentAreaFilled(false);
        Login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoginActionPerformed(evt);
            }
        });
        add(Login);
        Login.setBounds(410, 370, 190, 60);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/payroll_system/Backgrounds/Login.gif"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void ClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearActionPerformed
        username.setText(null);
        password.setText(null);
    }//GEN-LAST:event_ClearActionPerformed

    private void LoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoginActionPerformed
        
        if (username.getText().equalsIgnoreCase("Admin") && password.getText().equals("123")){
            JOptionPane.showMessageDialog(null, "Login Successfully!");
            frame.setContentPane(new Dashboard(frame));
            frame.revalidate();
        } else {
            while(attempt > 0){
   
      
        // Employee login
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            java.sql.Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");

            String query = "SELECT * FROM payroller_infos WHERE Firstname = ? AND ID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, username.getText().trim());
            ps.setString(2, password.getText().trim());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                
                JOptionPane.showMessageDialog(null, "Login Successful!");
                frame.setContentPane(new Dashboard(frame));
                frame.revalidate();
                
            } else {
                JOptionPane.showMessageDialog(null, "Invalid username or password.");
                attempt--;
                username.requestFocus();
                System.out.print(attempt);
                username.setText(null);
                password.setText(null);
               break;
                
            }
            rs.close();
            ps.close();
            con.close();

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error connecting to the database.");
            e.printStackTrace();
        }
        break;

    }
} 
             if (attempt == 0){
                 username.requestFocus();
                JOptionPane.showMessageDialog(null, "Attempts reached!");
                
                username.setEditable(false);
                password.setEditable(false);
                try{
                    Thread.sleep(5000);
                }catch(Exception e){
                    
                }
                username.setEditable(true);
                password.setEditable(true);
                attempt = 3;
                
            }
             
        
        
        
    }//GEN-LAST:event_LoginActionPerformed

    private void usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameActionPerformed
        
    }//GEN-LAST:event_usernameActionPerformed

    private void usernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_usernameKeyPressed
       
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){
            
            if (username.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Username is empty");
            } else {
                password.requestFocus();
            }
            
        }
    }//GEN-LAST:event_usernameKeyPressed

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordActionPerformed

    private void passwordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_passwordKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){
            
            if (password.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Username is empty");
            } else {
                Login.doClick();
            }}
    }//GEN-LAST:event_passwordKeyPressed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Clear;
    private javax.swing.JButton Login;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JTextField password;
    private javax.swing.JTextField username;
    // End of variables declaration//GEN-END:variables
}

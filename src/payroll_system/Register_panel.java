/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package payroll_system;

import java.awt.Color;
import java.awt.List;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDate;
import java.time.Year;
import java.util.Date;
import java.util.Random;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class Register_panel extends javax.swing.JPanel {

    private Frame frame;
    public String gender;
    public Timer x;
    public Register_panel(Frame frame) {
        initComponents();
        button_backgrounds();
        this.frame = frame;
        ButtonGroup group = new ButtonGroup();
        group.add(male); group.add(female);
        limit();
        loadRoles();
    }
    
    private void loadRoles() {
           
        try {
            java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/payroller", "root", "");
            String query = "SELECT Role FROM roles";
            java.sql.Statement stmt = conn.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Role.addItem(rs.getString("Role"));
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }
    
    public void clear(){
        firstname.setText(null);
        lastname.setText(null);
        Email.setText(null);
        Birthday.setText(null);
        Contact_info.setText(null);
        Role.setSelectedItem("Admin");
    }
    
    public void limit(){
       lastname.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
    if (str == null) return;
    if (getLength() + str.length() <= 500 ) {
        if (str.matches("^[A-Za-z\\s]+$")) { 
            super.insertString(offs, str, a);
        } else {
            JOptionPane.showMessageDialog(null, "Name cannot contain numbers or special characters.");
            lastname.setText(null); 
        }
    } else {
        JOptionPane.showMessageDialog(null, "Maximum characters reached!");
    }
            
            }
 });
        
       firstname.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
    if (str == null) return;
    if (getLength() + str.length() <= 500 ) {
        if (str.matches("^[A-Za-z\\s]+$")) { 
            super.insertString(offs, str, a);
        } else {
            JOptionPane.showMessageDialog(null, "Name cannot contain numbers or special characters.");
            firstname.setText(null); 
        }
    } else {
        JOptionPane.showMessageDialog(null, "Maximum characters reached!");
    }
            
            }
 });
               
               Contact_info.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a)
                    throws javax.swing.text.BadLocationException {
                if (str == null)
                    return;
                if ((getLength() + str.length() <= 11 && str.matches("\\d+"))) {
                    super.insertString(offs, str, a);
                } else if (!(getLength() + str.length() <= 11)) {
                  //   sfx(notify);
                    JOptionPane.showMessageDialog(null,
                            "Password should be limited to 4",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    Contact_info.setText("");
                } else if (!str.matches("\\d+")) {
                  Toolkit.getDefaultToolkit().beep();
                }
             }
        });
               
    }
    
    public void button_backgrounds(){
        firstname.setBackground(new Color(0,0,0,0));
        firstname.setOpaque(false);
        
        lastname.setBackground(new Color(0,0,0,0));
        lastname.setOpaque(false);
        
        Email.setBackground(new Color(0,0,0,0));
        Email.setOpaque(false);
        
        Birthday.setBackground(new Color(0,0,0,0));
        Birthday.setOpaque(false);
        
        Contact_info.setBackground(new Color(0,0,0,0));
        Contact_info.setOpaque(false);
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Email = new javax.swing.JTextField();
        firstname = new javax.swing.JTextField();
        lastname = new javax.swing.JTextField();
        register = new javax.swing.JButton();
        female = new javax.swing.JRadioButton();
        male = new javax.swing.JRadioButton();
        employees = new javax.swing.JButton();
        deduction = new javax.swing.JButton();
        dashboard = new javax.swing.JButton();
        exit = new javax.swing.JButton();
        Birthday = new javax.swing.JTextField();
        Role = new javax.swing.JComboBox<>();
        Contact_info = new javax.swing.JTextField();
        positions = new javax.swing.JButton();
        payroll = new javax.swing.JButton();
        salary = new javax.swing.JTextField();
        home = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        Email.setBackground(new java.awt.Color(60, 63, 65));
        Email.setBorder(null);
        Email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EmailActionPerformed(evt);
            }
        });
        Email.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                EmailKeyPressed(evt);
            }
        });
        add(Email);
        Email.setBounds(340, 280, 760, 40);

        firstname.setBackground(new java.awt.Color(60, 63, 65));
        firstname.setBorder(null);
        firstname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                firstnameActionPerformed(evt);
            }
        });
        firstname.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                firstnameKeyPressed(evt);
            }
        });
        add(firstname);
        firstname.setBounds(340, 150, 350, 50);

        lastname.setBackground(new java.awt.Color(60, 63, 65));
        lastname.setBorder(null);
        lastname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lastnameActionPerformed(evt);
            }
        });
        lastname.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                lastnameKeyPressed(evt);
            }
        });
        add(lastname);
        lastname.setBounds(740, 150, 360, 50);

        register.setBorderPainted(false);
        register.setContentAreaFilled(false);
        register.setDefaultCapable(false);
        register.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerActionPerformed(evt);
            }
        });
        add(register);
        register.setBounds(330, 610, 380, 70);

        female.setForeground(java.awt.Color.black);
        female.setText("Female");
        female.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                femaleActionPerformed(evt);
            }
        });
        add(female);
        female.setBounds(1040, 410, 90, 40);

        male.setForeground(java.awt.Color.black);
        male.setText("Male");
        male.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                maleActionPerformed(evt);
            }
        });
        add(male);
        male.setBounds(940, 410, 90, 40);

        employees.setBorderPainted(false);
        employees.setContentAreaFilled(false);
        employees.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employeesActionPerformed(evt);
            }
        });
        add(employees);
        employees.setBounds(40, 330, 130, 50);

        deduction.setBorderPainted(false);
        deduction.setContentAreaFilled(false);
        deduction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deductionActionPerformed(evt);
            }
        });
        add(deduction);
        deduction.setBounds(40, 230, 130, 50);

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

        Birthday.setForeground(java.awt.Color.black);
        Birthday.setBorder(null);
        add(Birthday);
        Birthday.setBounds(340, 410, 340, 40);

        add(Role);
        Role.setBounds(730, 530, 380, 50);

        Contact_info.setBorder(null);
        add(Contact_info);
        Contact_info.setBounds(340, 530, 350, 50);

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

        salary.setBorder(null);
        add(salary);
        salary.setBounds(730, 402, 187, 47);

        home.setBorderPainted(false);
        home.setContentAreaFilled(false);
        home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeActionPerformed(evt);
            }
        });
        add(home);
        home.setBounds(30, 560, 130, 50);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/payroll_system/Backgrounds/Register.png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void lastnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lastnameActionPerformed

    }//GEN-LAST:event_lastnameActionPerformed

    private void lastnameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_lastnameKeyPressed

        if (evt.getKeyCode() == KeyEvent.VK_ENTER){

            if (lastname.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Username is empty");
            } else {
                Email.requestFocus();
            }
        }
    }//GEN-LAST:event_lastnameKeyPressed

    private void firstnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_firstnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_firstnameActionPerformed

    private void firstnameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_firstnameKeyPressed
        
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){

            if (firstname.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Fullname is empty");
            } else {
                lastname.requestFocus();
            }
        }
    }//GEN-LAST:event_firstnameKeyPressed

    private void EmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_EmailActionPerformed

    private void EmailKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_EmailKeyPressed
        
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){

            if (Email.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Email is empty");
            } else {
                Birthday.requestFocus();
            }
        }
    }//GEN-LAST:event_EmailKeyPressed
public String fullname;
    private void registerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerActionPerformed
       
        if (!Email.getText().contains("@Gmail.com")){
            Email.requestFocus();
            JOptionPane.showMessageDialog(null, "Please fill in Email correctly Hint : @Gmail.com");
           
        } else {
            
                try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/payroller", "root", "");
        System.out.print("connection successful!");
        
        String query = "INSERT INTO payroller_infos (ID, Name, Firstname, Birthday, Gender, Address, Role, Salary, Hired) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        
        Random random = new Random();
        int random_id = random.nextInt(900000) + 100000;
        String random_ID = Integer.toString(random_id);
        
        fullname = firstname.getText() + " " + lastname.getText();
        if (fullname.length() > 0) {
        String capitalized = fullname.substring(0, 1).toUpperCase() + fullname.substring(1).toLowerCase();
        
        }
        
        //for the gender
        
        if (male.isSelected()){
            gender = "Male";
        } else if (female.isSelected()){
            gender = "Female";
        } else {
            System.out.print("Gender Unknown");
        }
        LocalDate today = LocalDate.now();
        System.out.println("Today's date is: " + today);
        
        ps.setString(1, Year.now().getValue() + " - " + random_ID);
        ps.setString(2, fullname);
        ps.setString(3, firstname.getText());
        ps.setString(4, Birthday.getText());
        ps.setString(5, gender);
        ps.setString(6, Email.getText());
        ps.setString(7, Role.getSelectedItem().toString());
        ps.setDouble(8, Double.parseDouble(salary.getText()));
        ps.setString(9, today.toString());
        
        if (ps.executeUpdate() > 0){
            JOptionPane.showMessageDialog(null, "User registered successfully!");
            clear();
            firstname.requestFocus();
            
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
        
    }//GEN-LAST:event_registerActionPerformed

    private void maleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_maleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_maleActionPerformed

    private void femaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_femaleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_femaleActionPerformed

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed

        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            frame.setContentPane(new Login_panel(frame)); frame.revalidate();
        }
    }//GEN-LAST:event_exitActionPerformed

    private void dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardActionPerformed
        frame.setContentPane(new Dashboard(frame)); frame.revalidate();
    }//GEN-LAST:event_dashboardActionPerformed

    private void deductionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deductionActionPerformed
        frame.setContentPane(new Deduction(frame)); frame.revalidate();
    }//GEN-LAST:event_deductionActionPerformed

    private void employeesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employeesActionPerformed
        frame.setContentPane(new Employees(frame)); frame.revalidate();
    }//GEN-LAST:event_employeesActionPerformed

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
    private javax.swing.JTextField Birthday;
    private javax.swing.JTextField Contact_info;
    private javax.swing.JTextField Email;
    private javax.swing.JComboBox<String> Role;
    private javax.swing.JButton dashboard;
    private javax.swing.JButton deduction;
    private javax.swing.JButton employees;
    private javax.swing.JButton exit;
    private javax.swing.JRadioButton female;
    private javax.swing.JTextField firstname;
    private javax.swing.JButton home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JTextField lastname;
    private javax.swing.JRadioButton male;
    private javax.swing.JButton payroll;
    private javax.swing.JButton positions;
    private javax.swing.JButton register;
    private javax.swing.JTextField salary;
    // End of variables declaration//GEN-END:variables
}

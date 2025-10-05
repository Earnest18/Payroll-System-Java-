/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payroll_system;

import java.util.ArrayList;

public class Slip_receipt {
    
    public static ArrayList<Slip_receipt> slip = new ArrayList<>();
    
    String ID, Name, Salary, Deduction, Net;
    
    public Slip_receipt(String ID, String Name, String Salary,String Deduction, String Net){
        this.ID = ID;
        this.Name = Name;
        this.Salary = Salary;
        this.Deduction = Deduction;
        this.Net = Net;
    }
}

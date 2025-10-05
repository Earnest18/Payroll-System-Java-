/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payroll_system;

import java.util.ArrayList;

public class New_hired_contructor {
    
    public static ArrayList<New_hired_contructor> new_hayrd = new ArrayList<>();
    
    private String name;
    private String id;
    private String role;
    private String hireDate;

    public New_hired_contructor(String name, String id, String role, String hireDate) {
        this.name = name;
        this.id = id;
        this.role = role;
        this.hireDate = hireDate;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getRole() { return role; }
    public String getHireDate() { return hireDate; }
}

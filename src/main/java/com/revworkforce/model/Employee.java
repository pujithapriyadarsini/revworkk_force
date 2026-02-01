package com.revworkforce.model;

import java.time.LocalDate;

public class Employee {

    private int employeeId;
    private String name;
    private String role;
    private int managerId;


    public Employee() {

    }

    public Employee(int employeeId, String name, String role, int managerId) {
        this.employeeId = employeeId;
        this.name = name;
        this.role = role;
        this.managerId = managerId;
    }


    public int getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public int getManagerId() { return managerId; }


    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }
    public void setName(String name) { this.name = name; }
    public void setRole(String role) { this.role = role; }
    public void setManagerId(int managerId) { this.managerId = managerId; }

    public void setJoiningDate(LocalDate joiningDate) {
    }
}

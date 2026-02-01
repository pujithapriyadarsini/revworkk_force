package com.revworkforce.ui;


import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.model.Employee;
import com.revworkforce.service.AuthService;
import com.revworkforce.util.Session;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
/*
public class LoginMenu {

    public static void show() {

        Scanner sc = new Scanner(System.in);
        AuthService authService = new AuthService();

        System.out.println("====== RevWorkForce Login ======");

        System.out.print("Employee ID: ");
        int empId = sc.nextInt();

        System.out.print("Password: ");
        String password = sc.next();

        Employee emp = authService.login(empId, password);

        if (emp == null) {
            System.out.println("Invalid credentials");
            return;
        }

        Session.loggedInEmployee = emp;

        System.out.println("Login successful");
        System.out.println("Welcome " + emp.getName());
    }


}
*/
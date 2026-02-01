package com.revworkforce.service;


import com.revworkforce.dao.EmployeeDAO;
import com.revworkforce.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.revworkforce.util.DBConnection;
public class AuthService {

    private EmployeeDAO employeeDAO = new EmployeeDAO();

    public Employee login(int empId, String password) {
        return employeeDAO.login(empId, password);
    }

    public void forgotPassword(Scanner sc) {
        System.out.print("Enter your Employee ID: ");
        int empId = Integer.parseInt(sc.nextLine());

        String selectSql = "SELECT email FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(selectSql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String email = rs.getString("email");

                System.out.println("A password reset is allowed for your account.");
                System.out.println("Employee Email: " + email);

                // Let the user reset password directly
                System.out.print("Enter new password: ");
                String newPassword = sc.nextLine();

                String updateSql = "UPDATE employees SET password = ? WHERE employee_id = ?";
                try (PreparedStatement psUpdate = con.prepareStatement(updateSql)) {
                    psUpdate.setString(1, newPassword);
                    psUpdate.setInt(2, empId);

                    int rows = psUpdate.executeUpdate();
                    if (rows > 0) {
                        System.out.println("Password updated successfully. Please login with your new password.");
                    } else {
                        System.out.println("Failed to update password. Please try again.");
                    }
                }

            } else {
                System.out.println("Employee ID not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package com.revworkforce.service;

import com.revworkforce.model.Employee;
import com.revworkforce.util.DBConnection;
import com.revworkforce.util.Session;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeService {

    private Scanner sc = new Scanner(System.in);

    // ================= EMPLOYEE MENU =================
    public void employeeMenu(int empId) {

        while (true) {
            System.out.println("\n---- Employee Menu ----");
            System.out.println("1. View My Profile");
            System.out.println("2. Update Profile");
            System.out.println("3. View Manager Details");
            System.out.println("4. View Employee Directory");
            System.out.println("5. Logout");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewProfile(empId);
                    break;

                case 2:
                    updateProfile(empId,sc);
                    break;

                case 3:
                    viewManager(empId);
                    break;

                case 4:
                    viewEmployeeDirectory();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ================= VIEW PROFILE =================
    private void viewProfile(int empId) {

        String sql = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- My Profile ---");
                System.out.println("ID: " + rs.getInt("employee_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Role: " + rs.getString("role"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPDATE PROFILE =================
    public void updateProfile(int empId, Scanner sc) {
        System.out.print("Enter new phone number: ");
        String phone = sc.next();

        System.out.print("Enter new email: ");
        String email = sc.next();

        System.out.print("Enter new address: ");
        String address = sc.next();

        System.out.print("Enter new password: ");
        String password = sc.next();
        String sql = "UPDATE employees SET phone = ?, email = ?, address = ?, password = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, phone);
            ps.setString(2, email);
            ps.setString(3, address);
            ps.setString(4, password);
            ps.setInt(5, empId);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Profile updated successfully.");
            } else {
                System.out.println("No employee found with ID: " + empId);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ================= VIEW MANAGER =================
    private void viewManager(int empId) {

        String sql =
                "SELECT m.employee_id, m.name, m.email " +
                        "FROM employees e JOIN employees m " +
                        "ON e.manager_id = m.employee_id " +
                        "WHERE e.employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- Manager Details ---");
                System.out.println("ID: " + rs.getInt("employee_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= EMPLOYEE DIRECTORY =================
    private void viewEmployeeDirectory() {

        String sql =
                "SELECT employee_id, name, department, designation " +
                        "FROM employees WHERE active = TRUE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Employee Directory ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("employee_id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("department") + " | " +
                                rs.getString("designation")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}

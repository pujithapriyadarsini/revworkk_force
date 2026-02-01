package com.revworkforce.dao;

import com.revworkforce.model.Employee;
import com.revworkforce.util.DBConnection;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;


import java.sql.*;

public class EmployeeDAO {

    public Employee login(int empId, String password) {

        String sql = """
            SELECT employee_id, name, role, manager_id
            FROM employees
            WHERE employee_id=? AND password=? AND active=1
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("name"),
                        rs.getString("role"),
                        rs.getInt("manager_id")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    // ================= ADMIN - ADD EMPLOYEE =================
    public void addEmployee(int id, String name, String role, Integer managerId, String password) {

        String sql =
                "INSERT INTO employees " +
                        "(employee_id, name, role, manager_id, password, active) " +
                        "VALUES (?, ?, ?, ?, ?, 1)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, role);

            if (managerId == null)
                ps.setNull(4, Types.INTEGER);
            else
                ps.setInt(4, managerId);

            ps.setString(5, password);

            ps.executeUpdate();
            System.out.println("Employee added successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= ADMIN - REMOVE EMPLOYEE =================
    public void deactivateEmployee(int empId) {

        String sql =
                "UPDATE employees SET active = 0 WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee deactivated successfully.");
            else
                System.out.println("Employee not found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ================= ADMIN - VIEW ALL EMPLOYEES =================
    public List<Employee> getAllEmployees() {

        List<Employee> list = new ArrayList<>();

        String sql =
                "SELECT employee_id, name, role, manager_id " +
                        "FROM employees WHERE active = 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("name"),
                        rs.getString("role"),
                        rs.getInt("manager_id")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void assignManager(int empId, Integer managerId) {

        String sql = "UPDATE employees SET manager_id = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (managerId == null) {
                ps.setNull(1, java.sql.Types.INTEGER);
            } else {
                ps.setInt(1, managerId);
            }

            ps.setInt(2, empId);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.out.println("Employee not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void assignDesignation(int empId, String designation) {

        String sql = "UPDATE employees SET designation = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, designation);
            ps.setInt(2, empId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Designation assigned successfully.");
            } else {
                System.out.println("Employee ID not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void assignDepartment(int empId, String department) {
        String sql = "UPDATE employees SET department = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);
            ps.setInt(2, empId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Department assigned successfully.");
            } else {
                System.out.println("Employee ID not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void assignPerformanceCycle(int empId, String cycleName, LocalDate startDate, LocalDate endDate) {
        String sql = "INSERT INTO employee_performance_cycle (employee_id, cycle_name, start_date, end_date) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, cycleName);
            ps.setDate(3, java.sql.Date.valueOf(startDate));
            ps.setDate(4, java.sql.Date.valueOf(endDate));

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Performance cycle assigned successfully.");
            } else {
                System.out.println("Employee ID not found or insert failed.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}



package com.revworkforce.dao;

import com.revworkforce.model.Goal;
import com.revworkforce.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GoalDAO {

    // Employee adds goal
    public void addGoal(int empId, String desc, String deadline) {

        String sql =
                "INSERT INTO goals (employee_id, description, deadline) " +
                        "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, desc);
            ps.setString(3, deadline);
            ps.executeUpdate();

            System.out.println("Goal added successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Employee views own goals
    public List<Goal> getEmployeeGoals(int empId) {

        List<Goal> list = new ArrayList<>();

        String sql =
                "SELECT goal_id, description, deadline, status " +
                        "FROM goals WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Goal(
                        rs.getInt("goal_id"),
                        empId,
                        null,
                        rs.getString("description"),
                        rs.getString("deadline"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Manager tracks team goals
    public List<Goal> getTeamGoals(int managerId) {

        List<Goal> list = new ArrayList<>();

        String sql =
                "SELECT g.goal_id, e.employee_id, e.name, " +
                        "g.description, g.deadline, g.status " +
                        "FROM goals g " +
                        "JOIN employees e ON g.employee_id = e.employee_id " +
                        "WHERE e.manager_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Goal(
                        rs.getInt("goal_id"),
                        rs.getInt("employee_id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("deadline"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

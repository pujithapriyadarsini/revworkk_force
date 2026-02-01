package com.revworkforce.dao;

import java.sql.*;
import java.util.*;
import com.revworkforce.model.PerformanceReview;
import com.revworkforce.util.DBConnection;

public class PerformanceDAO {

    // Employee submits review
    public void submitReview(PerformanceReview pr) {

        String sql =
                "INSERT INTO performance_reviews " +
                        "(employee_id, year, accomplishments, improvements, self_rating, status) " +
                        "VALUES (?, YEAR(CURDATE()), ?, ?, ?, 'SUBMITTED')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pr.getEmpId());
            ps.setString(2, pr.getAchievements());
            ps.setString(3, pr.getImprovements());
            ps.setInt(4, pr.getSelfRating());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Employee views own review
    public PerformanceReview getEmployeeReview(int empId) {

        PerformanceReview pr = null;

        String sql =
                "SELECT accomplishments, improvements, self_rating, " +
                        "manager_feedback, manager_rating " +
                        "FROM performance_reviews WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                pr = new PerformanceReview();
                pr.setAchievements(rs.getString("accomplishments"));
                pr.setImprovements(rs.getString("improvements"));
                pr.setSelfRating(rs.getInt("self_rating"));
                pr.setManagerFeedback(rs.getString("manager_feedback"));
                pr.setManagerRating(rs.getInt("manager_rating"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return pr;
    }

    // Manager views team reviews
    public List<PerformanceReview> getTeamReviews(int managerId) {

        List<PerformanceReview> list = new ArrayList<>();

        String sql =
                "SELECT p.review_id, e.employee_id, e.name, " +
                        "p.accomplishments, p.self_rating " +
                        "FROM performance_reviews p " +
                        "JOIN employees e ON p.employee_id = e.employee_id " +
                        "WHERE e.manager_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                PerformanceReview pr = new PerformanceReview();
                pr.setReviewId(rs.getInt("review_id"));
                pr.setEmpId(rs.getInt("employee_id"));
                pr.setEmployeeName(rs.getString("name"));
                pr.setAchievements(rs.getString("accomplishments"));
                pr.setSelfRating(rs.getInt("self_rating"));
                list.add(pr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Manager submits feedback
    public void submitManagerFeedback(int reviewId, String feedback, int rating) {

        String sql =
                "UPDATE performance_reviews " +
                        "SET manager_feedback=?, manager_rating=?, status='REVIEWED' " +
                        "WHERE review_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, feedback);
            ps.setInt(2, rating);
            ps.setInt(3, reviewId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

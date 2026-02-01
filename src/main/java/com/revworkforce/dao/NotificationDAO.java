package com.revworkforce.dao;

import com.revworkforce.model.Notification;
import com.revworkforce.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {

    // ADD notification
    public void addNotification(int empId, String message) {

        String sql =
                "INSERT INTO notifications (employee_id, message, is_read) VALUES (?, ?, 0)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, message);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UNREAD COUNT
    public int getUnreadCount(int empId) {

        String sql =
                "SELECT COUNT(*) FROM notifications WHERE employee_id=? AND is_read=0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // VIEW notifications
    public List<Notification> getEmployeeNotifications(int empId) {

        List<Notification> list = new ArrayList<>();

        String sql =
                "SELECT * FROM notifications WHERE employee_id=? ORDER BY notification_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Notification(
                        rs.getInt("notification_id"),
                        rs.getInt("employee_id"),
                        rs.getString("message"),
                        rs.getBoolean("is_read")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // MARK READ
    public void markAllAsRead(int empId) {

        String sql =
                "UPDATE notifications SET is_read=1 WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

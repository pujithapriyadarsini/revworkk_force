package com.revworkforce.dao;

import com.revworkforce.model.LeaveBalance;
import com.revworkforce.model.LeaveRequest;
import com.revworkforce.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaveDAO {

    // ================= APPLY LEAVE =================
    public void applyLeave(int empId, String type,
                           String from, String to, String reason) {

        String sql =
                "INSERT INTO leave_requests " +
                        "(employee_id, leave_type, from_date, to_date, reason, status) " +
                        "VALUES (?, ?, ?, ?, ?, 'PENDING')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, type);
            ps.setString(3, from);
            ps.setString(4, to);
            ps.setString(5, reason);

            ps.executeUpdate();

            // FETCH MANAGER ID
            String mgrSql = "SELECT manager_id FROM employees WHERE employee_id=?";
            int managerId = 0;

            try (PreparedStatement mgrPs = con.prepareStatement(mgrSql)) {
                mgrPs.setInt(1, empId);
                ResultSet rs = mgrPs.executeQuery();
                if (rs.next()) {
                    managerId = rs.getInt("manager_id");
                }
            }

            //  SEND NOTIFICATION TO MANAGER
            if (managerId > 0) {
                NotificationDAO notificationDAO = new NotificationDAO();
                String msg =
                        "New leave request from Employee ID " + empId +
                                " (" + type + ") from " + from + " to " + to;
                notificationDAO.addNotification(managerId, msg);
            }

            //System.out.println("Leave applied successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ================= EMPLOYEE - VIEW OWN LEAVES =================
    public List<LeaveRequest> getMyLeaves(int empId) {

        List<LeaveRequest> list = new ArrayList<>();

        String sql =
                "SELECT leave_id, leave_type, from_date, to_date, reason, status " +
                        "FROM leave_requests WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new LeaveRequest(
                        rs.getInt("leave_id"),
                        empId,
                        null,
                        rs.getString("leave_type"),
                        rs.getString("from_date"),
                        rs.getString("to_date"),
                        rs.getString("reason"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= MANAGER - VIEW TEAM PENDING LEAVES =================
    public List<LeaveRequest> getTeamPendingLeaves(int managerId) {

        List<LeaveRequest> list = new ArrayList<>();

        String sql =
                "SELECT lr.leave_id, e.employee_id, e.name, " +
                        "lr.leave_type, lr.from_date, lr.to_date, lr.reason, lr.status " +
                        "FROM leave_requests lr " +
                        "JOIN employees e ON lr.employee_id = e.employee_id " +
                        "WHERE e.manager_id = ? AND lr.status = 'PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new LeaveRequest(
                        rs.getInt("leave_id"),
                        rs.getInt("employee_id"),
                        rs.getString("name"),
                        rs.getString("leave_type"),
                        rs.getString("from_date"),
                        rs.getString("to_date"),
                        rs.getString("reason"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= CANCEL LEAVE =================
    public void cancelLeave(int leaveId, int empId) {

        String sql =
                "DELETE FROM leave_requests " +
                        "WHERE leave_id=? AND employee_id=? AND status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, leaveId);
            ps.setInt(2, empId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Leave cancelled successfully");
            } else {
                System.out.println("Cannot cancel leave");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= MANAGER APPROVE / REJECT =================
    public void updateLeaveStatus(int leaveId, String status, String comment) {

        String updateSql =
                "UPDATE leave_requests SET status=?, manager_comment=? WHERE leave_id=?";

        String empSql =
                "SELECT employee_id, leave_type, from_date, to_date FROM leave_requests WHERE leave_id=?";

        try (Connection con = DBConnection.getConnection()) {

            // update leave
            try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                ps.setString(1, status);
                ps.setString(2, comment);
                ps.setInt(3, leaveId);
                ps.executeUpdate();
            }

            // get employee info
            int empId = 0;
            String type = "";
            Date from = null;
            Date to = null;

            try (PreparedStatement ps = con.prepareStatement(empSql)) {
                ps.setInt(1, leaveId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    empId = rs.getInt("employee_id");
                    type = rs.getString("leave_type");
                    from = rs.getDate("from_date");
                    to = rs.getDate("to_date");
                }
            }

            // send notification
            NotificationDAO notificationDAO = new NotificationDAO();
            String msg = status.equals("APPROVED")
                    ? "Your " + type + " leave (" + from + " to " + to + ") was APPROVED"
                    : "Your leave was REJECTED: " + comment;

            notificationDAO.addNotification(empId, msg);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= ADMIN - VIEW ALL LEAVES =================
    public List<LeaveRequest> getAllLeaves() {

        List<LeaveRequest> list = new ArrayList<>();

        String sql =
                "SELECT lr.leave_id, e.employee_id, e.name, " +
                        "lr.leave_type, lr.from_date, lr.to_date, lr.reason, lr.status " +
                        "FROM leave_requests lr " +
                        "JOIN employees e ON lr.employee_id = e.employee_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new LeaveRequest(
                        rs.getInt("leave_id"),
                        rs.getInt("employee_id"),
                        rs.getString("name"),
                        rs.getString("leave_type"),
                        rs.getString("from_date"),
                        rs.getString("to_date"),
                        rs.getString("reason"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // ================= CALCULATE USED LEAVES =================
    public int getUsedLeaveDays(int empId, String leaveType) {

        String sql =
                "SELECT IFNULL(SUM(DATEDIFF(to_date, from_date) + 1), 0) AS used_days " +
                        "FROM leave_requests " +
                        "WHERE employee_id = ? " +
                        "AND leave_type = ? " +
                        "AND status = 'APPROVED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, leaveType);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("used_days");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
    // ================= ADMIN - UPDATE LEAVE POLICY =================
    public void updateLeaveQuota(String leaveType, int quota) {

        String sql = "UPDATE leave_types SET quota=? WHERE leave_type=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quota);
            ps.setString(2, leaveType);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= ADMIN - ADJUST LEAVE BALANCE =================
    public void adjustLeaveBalance(int empId, String type, int days) {

        // Validate column name
        if (!type.equals("cl") && !type.equals("sl") && !type.equals("pl")) {
            System.out.println("Invalid leave type.");
            return;
        }

        String sql = "UPDATE leave_balance SET " + type + "=? WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, days);
            ps.setInt(2, empId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ================= REPORT: EMPLOYEE WISE =================
    public List<LeaveRequest> getEmployeeLeaveReport(int empId) {

        List<LeaveRequest> list = new ArrayList<>();

        String sql =
                "SELECT lr.leave_id, e.employee_id, e.name, lr.leave_type, " +
                        "lr.from_date, lr.to_date, lr.status " +
                        "FROM leave_requests lr " +
                        "JOIN employees e ON lr.employee_id = e.employee_id " +
                        "WHERE e.employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new LeaveRequest(
                        rs.getInt("leave_id"),
                        rs.getInt("employee_id"),
                        rs.getString("name"),
                        rs.getString("leave_type"),
                        rs.getString("from_date"),
                        rs.getString("to_date"),
                        null,
                        rs.getString("status")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    // ================= EMPLOYEE CALENDAR =================
    // ================= VIEW EMPLOYEE CALENDAR =================
    public void viewEmployeeCalendar(int empId) {

        String sql =
                "SELECT h.holiday_date AS event_date, h.holiday_name AS event " +
                        "FROM holidays h " +
                        "UNION ALL " +
                        "SELECT lr.from_date AS event_date, " +
                        "CONCAT('Leave: ', lr.leave_type) AS event " +
                        "FROM leave_requests lr " +
                        "WHERE lr.employee_id = ? AND lr.status = 'APPROVED' " +
                        "ORDER BY event_date";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- Employee Calendar ----");
            System.out.println("Date       | Event");
            System.out.println("---------------------------");

            boolean hasData = false;

            while (rs.next()) {
                hasData = true;
                System.out.println(
                        rs.getDate("event_date") + " | " +
                                rs.getString("event")
                );
            }

            if (!hasData) {
                System.out.println("No calendar entries found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ================= ADD HOLIDAY =================
    public void addHoliday(String name, String date) {

        String sql =
                "INSERT INTO holidays (holiday_name, holiday_date) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, date);

            ps.executeUpdate();
            System.out.println("Holiday added successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ================= VIEW HOLIDAYS =================
    public void viewHolidays() {

        String sql = "SELECT holiday_date, holiday_name FROM holidays ORDER BY holiday_date";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nDate       | Holiday");
            System.out.println("-----------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getDate("holiday_date") + " | " +
                                rs.getString("holiday_name")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

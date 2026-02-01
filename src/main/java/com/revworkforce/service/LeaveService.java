package com.revworkforce.service;

import com.revworkforce.dao.HolidayDAO;
import com.revworkforce.dao.LeaveDAO;
import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.model.Holiday;
import com.revworkforce.model.LeaveBalance;
import com.revworkforce.model.LeaveRequest;

import java.util.List;
import java.util.Scanner;

public class LeaveService {
    private static final int TOTAL_CL = 12;
    private static final int TOTAL_SL = 10;
    private static final int TOTAL_PL = 15;

    private LeaveDAO leaveDAO = new LeaveDAO();
    private Scanner sc = new Scanner(System.in);

    // ================= EMPLOYEE LEAVE MENU =================
    // THIS METHOD IS CALLED FROM MainApp
    public void employeeLeaveMenu(int empId) {

        while (true) {
            System.out.println("\n---- Leave Menu ----");
            System.out.println("1. Apply Leave");
            System.out.println("2. View My Leaves");
            System.out.println("3. Cancel Leave");
            System.out.println("4. View Holiday Calendar");
            System.out.println("5. View Balance Leaves");
            System.out.println("6. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    applyLeaveUI(empId);
                    break;

                case 2:
                    showMyLeaves(empId);
                    break;

                case 3:
                    cancelLeaveUI(empId);
                    break;
                case 4:
                    viewHolidayCalendar();
                    break;
                case 5:
                    viewLeaveBalance(empId);
                    break;


                case 6:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ================= APPLY LEAVE =================

    private void applyLeaveUI(int empId) {

        System.out.print("Leave Type (CL/SL/PL): ");
        String type = sc.next();

        System.out.print("From Date (yyyy-mm-dd): ");
        String from = sc.next();

        System.out.print("To Date (yyyy-mm-dd): ");
        String to = sc.next();

        sc.nextLine();
        System.out.print("Reason: ");
        String reason = sc.nextLine();

        leaveDAO.applyLeave(empId, type, from, to, reason);
        System.out.println("Leave applied successfully.");
    }

    // ================= VIEW MY LEAVES =================
    private void showMyLeaves(int empId) {

        List<LeaveRequest> leaves = leaveDAO.getMyLeaves(empId);

        if (leaves.isEmpty()) {
            System.out.println("No leave records found.");
            return;
        }

        System.out.println("\nLeaveID | Type | From | To | Status");

        for (LeaveRequest l : leaves) {
            System.out.println(
                    l.getLeaveId() + " | " +
                            l.getLeaveType() + " | " +
                            l.getFromDate() + " | " +
                            l.getToDate() + " | " +
                            l.getStatus()
            );
        }
    }

    // ================= CANCEL LEAVE =================
    private void cancelLeaveUI(int empId) {

        System.out.print("Enter Leave ID to cancel: ");
        int leaveId = sc.nextInt();

        leaveDAO.cancelLeave(leaveId, empId);
        System.out.println("Leave cancelled (if pending).");
    }

    // ================= SERVICE METHODS (OPTIONAL USE) =================
    // These are SAFE if EmployeeMenu is also used elsewhere

    public void applyLeave(int empId,
                           String type,
                           String from,
                           String to,
                           String reason) {
        leaveDAO.applyLeave(empId, type, from, to, reason);
    }

    public List<LeaveRequest> viewMyLeaves(int empId) {
        return leaveDAO.getMyLeaves(empId);
    }

    public void cancelLeave(int leaveId, int empId) {
        leaveDAO.cancelLeave(leaveId, empId);
    }
    // ================= ADMIN - VIEW ALL LEAVES =================
    public void adminViewAllLeaves() {

        List<LeaveRequest> leaves = leaveDAO.getAllLeaves();

        if (leaves.isEmpty()) {
            System.out.println("No leave records found.");
            return;
        }

        System.out.println(
                "\nLeaveID | EmpID | Name | Type | From | To | Status"
        );

        for (LeaveRequest l : leaves) {
            System.out.println(
                    l.getLeaveId() + " | " +
                            l.getEmployeeId() + " | " +
                            l.getEmployeeName() + " | " +
                            l.getLeaveType() + " | " +
                            l.getFromDate() + " | " +
                            l.getToDate() + " | " +
                            l.getStatus()
            );
        }
    }
    private HolidayDAO holidayDAO = new HolidayDAO();
    private void viewHolidayCalendar() {

        List<Holiday> holidays = holidayDAO.getAllHolidays();

        if (holidays.isEmpty()) {
            System.out.println("No holidays configured.");
            return;
        }

        System.out.println("\nDate | Holiday");

        for (Holiday h : holidays) {
            System.out.println(
                    h.getDate() + " | " + h.getName()
            );
        }
    }

    private void viewLeaveBalance(int empId) {

        int usedCL = leaveDAO.getUsedLeaveDays(empId, "CL");
        int usedSL = leaveDAO.getUsedLeaveDays(empId, "SL");
        int usedPL = leaveDAO.getUsedLeaveDays(empId, "PL");

        int remCL = TOTAL_CL - usedCL;
        int remSL = TOTAL_SL - usedSL;
        int remPL = TOTAL_PL - usedPL;

        if (remCL < 0) remCL = 0;
        if (remSL < 0) remSL = 0;
        if (remPL < 0) remPL = 0;

        System.out.println("\n---- Leave Balance ----");
        System.out.println("CL : " + remCL + " days left");
        System.out.println("SL : " + remSL + " days left");
        System.out.println("PL : " + remPL + " days left");
    }


}

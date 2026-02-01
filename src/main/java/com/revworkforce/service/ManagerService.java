package com.revworkforce.service;

import java.util.List;
import java.util.Scanner;

import com.revworkforce.dao.LeaveDAO;
import com.revworkforce.model.LeaveRequest;

public class ManagerService {

    private Scanner sc = new Scanner(System.in);
    private LeaveDAO leaveDAO = new LeaveDAO();

    // ================= MANAGER LEAVE MENU =================
    public void managerLeaveMenu(int managerId) {

        while (true) {
            System.out.println("\n---- Manager Leave Menu ----");
            System.out.println("1. View Pending Leave Requests");
            System.out.println("2. Approve / Reject Leave");
            System.out.println("3. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewPendingLeaves(managerId);
                    break;

                case 2:
                    processLeaveRequest(managerId);
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ================= VIEW PENDING LEAVES =================
    private void viewPendingLeaves(int managerId) {

        List<LeaveRequest> leaves =
                leaveDAO.getTeamPendingLeaves(managerId);

        if (leaves.isEmpty()) {
            System.out.println("No pending leave requests.");
            return;
        }

        System.out.println("\nLeaveID | EmpID | Name | Type | From | To | Reason");

        for (LeaveRequest l : leaves) {
            System.out.println(
                    l.getLeaveId() + " | " +
                            l.getEmployeeId() + " | " +
                            l.getEmployeeName() + " | " +
                            l.getLeaveType() + " | " +
                            l.getFromDate() + " | " +
                            l.getToDate() + " | " +
                            l.getReason()
            );
        }
    }

    // ================= APPROVE / REJECT LEAVE =================
    private void processLeaveRequest(int managerId) {

        List<LeaveRequest> leaves =
                leaveDAO.getTeamPendingLeaves(managerId);

        if (leaves.isEmpty()) {
            System.out.println("No pending leave requests to process.");
            return;
        }

        System.out.print("Enter Leave ID: ");
        int leaveId = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.print("Approve or Reject (A/R): ");
        String decision = sc.nextLine().trim().toUpperCase();

        System.out.print("Manager Comment: ");
        String comment = sc.nextLine();

        if (decision.equals("A")) {
            leaveDAO.updateLeaveStatus(leaveId, "APPROVED", comment);
            System.out.println("Leave approved successfully.");
        }
        else if (decision.equals("R")) {
            leaveDAO.updateLeaveStatus(leaveId, "REJECTED", comment);
            System.out.println("Leave rejected successfully.");
        }
        else {
            System.out.println("Invalid choice.");
        }
    }
}

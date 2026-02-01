package com.revworkforce.ui;

import com.revworkforce.model.LeaveRequest;
import com.revworkforce.model.Notification;
import com.revworkforce.service.LeaveService;
import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.util.Session;


import java.util.List;
import java.util.Scanner;
/*
public class EmployeeMenu {

    public static void show() {

        Scanner sc = new Scanner(System.in);
        LeaveService leaveService = new LeaveService();
        NotificationDAO notificationDAO = new NotificationDAO();

        int empId = Session.loggedInEmployee.getEmployeeId();

        while (true) {
            System.out.println("\n--- Employee Menu ---");
            System.out.println("1. Apply Leave");
            System.out.println("2. View My Leaves");
            System.out.println("3. Cancel Leave");
            System.out.println("4. View Notifications");
            System.out.println("5. Logout");

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Leave Type (CL/SL/PL): ");
                    String type = sc.next();

                    System.out.print("From Date (yyyy-mm-dd): ");
                    String from = sc.next();

                    System.out.print("To Date (yyyy-mm-dd): ");
                    String to = sc.next();

                    sc.nextLine();
                    System.out.print("Reason: ");
                    String reason = sc.nextLine();

                    leaveService.applyLeave(empId, type, from, to, reason);
                    break;

                case 2:
                    List<LeaveRequest> leaves =
                            leaveService.viewMyLeaves(empId);

                    if (leaves.isEmpty()) {
                        System.out.println("No leave records found.");
                    } else {
                        for (LeaveRequest lr : leaves) {
                            System.out.println(
                                    lr.getLeaveId() + " | " +
                                            lr.getLeaveType() + " | " +
                                            lr.getStatus()
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Leave ID: ");
                    int leaveId = sc.nextInt();
                    leaveService.cancelLeave(leaveId, empId);
                    break;

                case 4:
                    List<Notification> notes =
                            notificationDAO.getEmployeeNotifications(empId);

                    if (notes.isEmpty()) {
                        System.out.println("No notifications.");
                    } else {
                        System.out.println("\n--- Notifications ---");
                        for (Notification n : notes) {
                            System.out.println("- " + n.getMessage());
                        }
                        notificationDAO.markAllAsRead(empId);
                    }
                    break;

                case 5:
                    System.out.println("Logged out successfully.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

}
*/

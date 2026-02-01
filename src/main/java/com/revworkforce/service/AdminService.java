package com.revworkforce.service;

import com.revworkforce.dao.EmployeeDAO;
import com.revworkforce.dao.LeaveDAO;
import com.revworkforce.dao.NotificationDAO;

import com.revworkforce.model.LeaveRequest;

import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;
import com.revworkforce.model.Employee;


public class AdminService {

    private Scanner sc = new Scanner(System.in);
    private EmployeeDAO employeeDAO = new EmployeeDAO();
    private LeaveDAO leaveDAO = new LeaveDAO();

    // ================= ADMIN DASHBOARD =================
    public void adminDashboard() {

        while (true) {
            System.out.println("1. Employee Management");
            System.out.println("2. View All Leaves");
            System.out.println("3. Leave Policy Management");
            System.out.println("4. Adjust Leave Balance for Employee");
            System.out.println("5. Generate Employee Leave Report");
            System.out.println("6. View Leave Calender");
            System.out.println("7. Set Employee Leave Calender");
            System.out.println("8. Send Announcement");
            System.out.println("9.  System Configuration");

            System.out.println("10. Logout");


            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    employeeManagementMenu();
                    break;

                case 2:
                    adminLeaveMenu();
                    break;

                case 3:
                    updateLeavePolicyUI();
                    break;

                case 4:
                    adjustLeaveBalanceUI();
                    break;
                case 5:
                    generateEmployeeReportUI();
                    break;

                case 6:
                    viewEmployeeCalendarUI();
                    break;
                case 7:
                    holidayManagementUI() ;
                    break;
                case 8:
                    sendAnnouncementUI();
                    break;

                case 9:
                    systemConfigMenu();
                    break;



                case 10:
                    System.out.println("Logged out successfully.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }

        }
    }

    // ================= EMPLOYEE MANAGEMENT =================

    private void employeeManagementMenu() {

        while (true) {
            System.out.println("\n---- Employee Management ----");
            System.out.println("1. Add Employee");
            System.out.println("2. Remove Employee");
            System.out.println("3. Assign / Change Manager");
            System.out.println("4. View All Employees");
            System.out.println("5. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployeeUI();
                    break;

                case 2:
                    removeEmployeeUI();
                    break;

                case 3:
                    assignManagerUI();
                    break;

                case 4:
                    viewAllEmployees();
                    break;
                case 5:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addEmployeeUI() {

        System.out.print("Employee ID: ");
        int id = sc.nextInt();

        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Role (EMPLOYEE / MANAGER / ADMIN): ");
        String role = sc.next().toUpperCase();

        Integer managerId = null;
        if (!role.equals("ADMIN")) {
            System.out.print("Manager ID (or 0 if none): ");
            int mid = sc.nextInt();
            managerId = (mid == 0) ? null : mid;
        }

        System.out.print("Password: ");
        String password = sc.next();

        employeeDAO.addEmployee(id, name, role, managerId, password);
    }

    private void removeEmployeeUI() {

        System.out.print("Enter Employee ID to remove: ");
        int empId = sc.nextInt();
        employeeDAO.deactivateEmployee(empId);
    }

    // ================= ADMIN LEAVE MENU =================
    public void adminLeaveMenu() {

        while (true) {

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

            // ACTION MENU
            System.out.println("\n---- Admin Leave Actions ----");
            System.out.println("1. Reject a Leave");
            System.out.println("2. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    rejectLeaveUI();
                    break;

                case 2:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void rejectLeaveUI() {

        System.out.print("Enter Leave ID to reject: ");
        int leaveId = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.print("Admin Comment: ");
        String comment = sc.nextLine();

        leaveDAO.updateLeaveStatus(leaveId, "REJECTED", comment);
        System.out.println("Leave rejected successfully.");
    }

    private void viewAllEmployees() {

        List<Employee> employees = employeeDAO.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No active employees found.");
            return;
        }

        System.out.println("\nEmpID | Name | Role | ManagerID");

        for (Employee e : employees) {
            System.out.println(
                    e.getEmployeeId() + " | " +
                            e.getName() + " | " +
                            e.getRole() + " | " +
                            (e.getManagerId() == 0 ? "-" : e.getManagerId())
            );
        }
    }

    private void assignManagerUI() {

        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();

        System.out.println("Choose action:");
        System.out.println("0 - Remove Manager");
        System.out.println("1 - Assign / Change Manager");
        System.out.print("Choice: ");

        int choice = sc.nextInt();

        if (choice == 0) {
            // REMOVE MANAGER
            employeeDAO.assignManager(empId, null);
            System.out.println("Manager removed successfully.");

        } else if (choice == 1) {
            // UPDATE MANAGER
            System.out.print("Enter New Manager ID: ");
            int managerId = sc.nextInt();

            employeeDAO.assignManager(empId, managerId);
            System.out.println("Manager updated successfully.");

        } else {
            System.out.println("Invalid choice.");
        }


    }
    private void updateLeavePolicyUI() {

        System.out.print("Leave Type (CL/SL/PL): ");
        String type = sc.next().toUpperCase();

        System.out.print("New Quota: ");
        int quota = sc.nextInt();

        leaveDAO.updateLeaveQuota(type, quota);
        System.out.println("Leave policy updated.");
    }
    private void adjustLeaveBalanceUI() {

        System.out.print("Employee ID: ");
        int empId = sc.nextInt();

        System.out.print("Leave Type (CL/SL/PL): ");
        String type = sc.next().toLowerCase();

        System.out.print("New Balance: ");
        int days = sc.nextInt();

        leaveDAO.adjustLeaveBalance(empId, type, days);
        System.out.println("Leave balance updated.");
    }

    private void generateEmployeeReportUI() {

        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();

        List<LeaveRequest> report =
                leaveDAO.getEmployeeLeaveReport(empId);

        if (report.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        System.out.println("\nEmpID | Name | Type | From | To | Status");

        for (LeaveRequest l : report) {
            System.out.println(
                    l.getEmployeeId() + " | " +
                            l.getEmployeeName() + " | " +
                            l.getLeaveType() + " | " +
                            l.getFromDate() + " | " +
                            l.getToDate() + " | " +
                            l.getStatus()
            );
        }
    }
    private void viewEmployeeCalendarUI() {

        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();

        leaveDAO.viewEmployeeCalendar(empId);
    }
    private void holidayManagementUI() {

        while (true) {
            System.out.println("\n---- Holiday Management ----");
            System.out.println("1. Add Holiday");
            System.out.println("2. View Holidays");
            System.out.println("3. Back");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Holiday Name: ");
                    String name = sc.nextLine();

                    System.out.print("Holiday Date (yyyy-mm-dd): ");
                    String date = sc.next();

                    leaveDAO.addHoliday(name, date);
                    break;

                case 2:
                    leaveDAO.viewHolidays();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
    private void sendAnnouncementUI() {

        sc.nextLine();
        System.out.print("Announcement Message: ");
        String msg = sc.nextLine();

        NotificationDAO dao = new NotificationDAO();
        List<Employee> employees = employeeDAO.getAllEmployees();

        for (Employee e : employees) {
            dao.addNotification(e.getEmployeeId(), "[Announcement] " + msg);
        }

        System.out.println("Announcement sent to all employees.");
    }

    public void systemConfigMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n---- System Configuration ----");
            System.out.println("1. Assign Department to Employee");
            System.out.println("2. Assign Designation to Employee");
            System.out.println("3. Assign Performance Cycle to Employee");
            System.out.println("4. Back");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch(choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int empIdDept = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Department Name: ");
                    String dept = sc.nextLine();
                    employeeDAO.assignDepartment(empIdDept, dept);
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int empIdDesig = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Designation Name: ");
                    String desig = sc.nextLine();
                    employeeDAO.assignDesignation(empIdDesig, desig);
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int empIdPerf = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Performance Cycle Name: ");
                    String cycleName = sc.nextLine();

                    System.out.print("Enter Start Date (dd/MM/yyyy): ");
                    LocalDate startDate = LocalDate.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                    System.out.print("Enter End Date (dd/MM/yyyy): ");
                    LocalDate endDate = LocalDate.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                    employeeDAO.assignPerformanceCycle(empIdPerf, cycleName, startDate, endDate);
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }


}
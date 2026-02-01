package com.revworkforce;

import java.util.Scanner;

import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.model.Employee;
import com.revworkforce.service.*;
import com.revworkforce.util.Session;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService authService = new AuthService();

        logger.info("=================================");
        logger.info("      Welcome to RevWorkForce     ");
        logger.info("=================================");

        boolean appRunning = true;

        while (appRunning) {

            Employee emp = null;

            // ============== LOGIN MENU ==============
            while (emp == null) {
                logger.info("1. Login");
                logger.info("2. Forgot Password");
                logger.info("3. Exit");
                System.out.print("Choose option: ");

                int choice;
                try {
                    choice = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    logger.warn("Invalid menu input");
                    continue;
                }

                switch (choice) {
                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int empId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Password: ");
                        String password = sc.nextLine();

                        emp = authService.login(empId, password);

                        if (emp == null) {
                            logger.warn("Login failed for Employee ID: {}", empId);
                        } else {
                            Session.loggedInEmployee = emp;
                            logger.info("Login successful for Employee ID: {}", empId);
                            logger.info("Welcome {}", emp.getName());
                        }
                        break;

                    case 2:
                        logger.info("Forgot password selected");
                        authService.forgotPassword(sc);
                        break;

                    case 3:
                        logger.info("Application exited by user");
                        return;

                    default:
                        logger.warn("Invalid menu option selected");
                }
            }

            // ============== UNREAD ANNOUNCEMENTS ==============
            if (!emp.getRole().equalsIgnoreCase("ADMIN")) {
                NotificationDAO dao = new NotificationDAO();
                int unread = dao.getUnreadCount(emp.getEmployeeId());
                if (unread > 0) {
                    logger.info("Employee {} has {} unread announcements",
                            emp.getEmployeeId(), unread);
                }
            }

            // ============== DASHBOARDS ==============
            boolean loggedIn = true;

            EmployeeService employeeService = new EmployeeService();
            LeaveService leaveService = new LeaveService();
            PerformanceService performanceService = new PerformanceService();
            ManagerService managerService = new ManagerService();

            while (loggedIn) {

                if (emp.getRole().equalsIgnoreCase("EMPLOYEE")) {

                    logger.info("Employee dashboard opened for {}", emp.getEmployeeId());

                    System.out.println("\n---- Employee Dashboard ----");
                    System.out.println("1. Profile");
                    System.out.println("2. Leave");
                    System.out.println("3. Performance");
                    System.out.println("4. Announcements");
                    System.out.println("5. Logout");
                    System.out.print("Choose option: ");

                    int ch = Integer.parseInt(sc.nextLine());

                    switch (ch) {
                        case 1 -> employeeService.employeeMenu(emp.getEmployeeId());
                        case 2 -> leaveService.employeeLeaveMenu(emp.getEmployeeId());
                        case 3 -> performanceService.employeePerformanceMenu(emp.getEmployeeId());
                        case 4 -> new NotificationService().viewMyNotifications(emp.getEmployeeId());
                        case 5 -> {
                            loggedIn = false;
                            logger.info("Employee {} logged out", emp.getEmployeeId());
                        }
                        default -> logger.warn("Invalid dashboard option");
                    }
                }

                else if (emp.getRole().equalsIgnoreCase("MANAGER")) {

                    logger.info("Manager dashboard opened for {}", emp.getEmployeeId());

                    System.out.println("\n---- Manager Dashboard ----");
                    System.out.println("1. Profile");
                    System.out.println("2. Leave Approvals");
                    System.out.println("3. Performance");
                    System.out.println("4. Goals");
                    System.out.println("5. Announcements");
                    System.out.println("6. Logout");
                    System.out.print("Choose option: ");

                    int ch = Integer.parseInt(sc.nextLine());

                    switch (ch) {
                        case 1 -> employeeService.employeeMenu(emp.getEmployeeId());
                        case 2 -> managerService.managerLeaveMenu(emp.getEmployeeId());
                        case 3 -> performanceService.managerPerformanceMenu(emp.getEmployeeId());
                        case 4 -> new GoalService().managerGoalTracking(emp.getEmployeeId());
                        case 5 -> new NotificationService().viewMyNotifications(emp.getEmployeeId());
                        case 6 -> {
                            loggedIn = false;
                            logger.info("Manager {} logged out", emp.getEmployeeId());
                        }
                        default -> logger.warn("Invalid dashboard option");
                    }
                }

                else if (emp.getRole().equalsIgnoreCase("ADMIN")) {
                    logger.info("Admin dashboard opened");
                    new AdminService().adminDashboard();
                    loggedIn = false;
                }
            }

            System.out.print("\nDo you want to login again? (Y/N): ");
            String again = sc.nextLine().trim().toUpperCase();

            if (!again.equals("Y")) {
                appRunning = false;
            }
        }

        logger.info("Thank you for using RevWorkForce. Goodbye!");
        sc.close();
    }
}

package com.revworkforce.service;

import com.revworkforce.dao.GoalDAO;
import com.revworkforce.model.Goal;

import java.util.List;
import java.util.Scanner;

public class GoalService {

    private Scanner sc = new Scanner(System.in);
    private GoalDAO dao = new GoalDAO();

    // Employee goal menu
    public void employeeGoalMenu(int empId) {

        while (true) {
            System.out.println("\n---- Goal Management ----");
            System.out.println("1. Add Goal");
            System.out.println("2. View My Goals");
            System.out.println("3. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Goal Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Deadline (yyyy-mm-dd): ");
                    String deadline = sc.nextLine();

                    dao.addGoal(empId, desc, deadline);
                    break;

                case 2:
                    List<Goal> goals = dao.getEmployeeGoals(empId);

                    if (goals.isEmpty()) {
                        System.out.println("No goals found.");
                        break;
                    }

                    System.out.println("\nGoalID | Description | Deadline | Status");
                    for (Goal g : goals) {
                        System.out.println(
                                g.getGoalId() + " | " +
                                        g.getDescription() + " | " +
                                        g.getDeadline() + " | " +
                                        g.getStatus()
                        );
                    }
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // Manager tracks goals
    public void managerGoalTracking(int managerId) {

        List<Goal> goals = dao.getTeamGoals(managerId);

        if (goals.isEmpty()) {
            System.out.println("No team goals found.");
            return;
        }

        System.out.println("\nGoalID | EmpID | Name | Description | Deadline | Status");

        for (Goal g : goals) {
            System.out.println(
                    g.getGoalId() + " | " +
                            g.getEmployeeId() + " | " +
                            g.getEmployeeName() + " | " +
                            g.getDescription() + " | " +
                            g.getDeadline() + " | " +
                            g.getStatus()
            );
        }
    }
}

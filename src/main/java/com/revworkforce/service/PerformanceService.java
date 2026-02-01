package com.revworkforce.service;

import java.util.List;
import java.util.Scanner;

import com.revworkforce.dao.PerformanceDAO;
import com.revworkforce.model.PerformanceReview;

public class PerformanceService {

    private PerformanceDAO dao = new PerformanceDAO();
    private Scanner sc = new Scanner(System.in);

    // Employee side
    public void employeePerformanceMenu(int empId) {
        GoalService goalService = new GoalService(); // instantiate once

        while (true) { // loop to keep showing the menu
            System.out.println("\n1. Submit Performance Review");
            System.out.println("2. View My Review");
            System.out.println("3. Goal Management");
            System.out.println("4. Back");
            System.out.print("Choose: ");
            int ch = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (ch) {
                case 1:
                    // Submit performance review
                    PerformanceReview pr = new PerformanceReview();
                    pr.setEmpId(empId);

                    System.out.print("Achievements: ");
                    pr.setAchievements(sc.nextLine());

                    System.out.print("Areas of Improvement: ");
                    pr.setImprovements(sc.nextLine());

                    System.out.print("Self Rating (1-5): ");
                    pr.setSelfRating(sc.nextInt());
                    sc.nextLine(); // consume newline

                    dao.submitReview(pr);
                    System.out.println("Performance review submitted.");
                    break;

                case 2:
                    // View my review
                    PerformanceReview review = dao.getEmployeeReview(empId);
                    if (review == null) {
                        System.out.println("No review submitted yet.");
                    } else {
                        System.out.println("Achievements: " + review.getAchievements());
                        System.out.println("Improvements: " + review.getImprovements());
                        System.out.println("Self Rating: " + review.getSelfRating());
                        System.out.println("Manager Feedback: " + review.getManagerFeedback());
                        System.out.println("Manager Rating: " + review.getManagerRating());
                    }
                    break;

                case 3:
                    // Goal management
                    goalService.employeeGoalMenu(empId);
                    break;

                case 4:
                    // Back to Employee Dashboard
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    // Manager side
    public void managerPerformanceMenu(int managerId) {

        List<PerformanceReview> reviews = dao.getTeamReviews(managerId);

        if (reviews.isEmpty()) {
            System.out.println("No team reviews available.");
            return;
        }

        for (PerformanceReview pr : reviews) {
            System.out.println(
                    pr.getReviewId() + " | " +
                            pr.getEmployeeName() + " | " +
                            pr.getSelfRating());
        }

        System.out.print("Enter Review ID to give feedback: ");
        int rid = sc.nextInt();
        sc.nextLine();

        System.out.print("Feedback: ");
        String feedback = sc.nextLine();

        System.out.print("Rating (1-5): ");
        int rating = sc.nextInt();

        dao.submitManagerFeedback(rid, feedback, rating);
        System.out.println("Feedback submitted.");
    }
}

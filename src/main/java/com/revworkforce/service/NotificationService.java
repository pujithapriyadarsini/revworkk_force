package com.revworkforce.service;

import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.model.Notification;

import java.util.List;

public class NotificationService {

    private NotificationDAO dao = new NotificationDAO();

    public void viewMyNotifications(int empId) {

        List<Notification> list = dao.getEmployeeNotifications(empId);

        if (list.isEmpty()) {
            System.out.println("No announcements.");
            return;
        }

        System.out.println("\n---- Announcements ----");

        for (Notification n : list) {
            System.out.println(
                    (n.isRead() ? " " : "[NEW] ") + n.getMessage()
            );
        }

        dao.markAllAsRead(empId);
    }
}

package com.revworkforce.model;

public class Notification {

    private int id;
    private int employeeId;
    private String message;
    private boolean read;

    public Notification(int id, int employeeId, String message, boolean read) {
        this.id = id;
        this.employeeId = employeeId;
        this.message = message;
        this.read = read;
    }

    public int getId() {
        return id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getMessage() {
        return message;
    }

    public boolean isRead() {
        return read;
    }
}

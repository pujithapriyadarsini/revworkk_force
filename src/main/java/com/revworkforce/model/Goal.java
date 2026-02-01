package com.revworkforce.model;

public class Goal {

    private int goalId;
    private int employeeId;
    private String employeeName;
    private String description;
    private String deadline;
    private String status;

    public Goal(int goalId, int employeeId, String employeeName,
                String description, String deadline, String status) {
        this.goalId = goalId;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.description = description;
        this.deadline = deadline;
        this.status = status;
    }

    public int getGoalId() { return goalId; }
    public int getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getDescription() { return description; }
    public String getDeadline() { return deadline; }
    public String getStatus() { return status; }
}

package com.revworkforce.model;

public class LeaveRequest {

    private int leaveId;
    private int employeeId;
    private String employeeName;
    private String leaveType;
    private String fromDate;
    private String toDate;
    private String reason;
    private String status;

    public LeaveRequest(int leaveId, int employeeId, String employeeName,
                        String leaveType, String fromDate,
                        String toDate, String reason, String status) {

        this.leaveId = leaveId;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.leaveType = leaveType;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.reason = reason;
        this.status = status;
    }

    public int getLeaveId() {
        return leaveId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public String getFromDate() {
        return fromDate;
    }

    public String getToDate() {
        return toDate;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }
}

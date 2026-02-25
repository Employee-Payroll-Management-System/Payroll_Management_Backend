package com.payroll.attendance_leave_service.exception;

public class InsufficientLeaveException extends RuntimeException {
    public InsufficientLeaveException(String message) {
        super(message);
    }
}

package com.payroll.attendance_leave_service.service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.payroll.attendance_leave_service.exception.InsufficientLeaveException;
import com.payroll.attendance_leave_service.exception.ResourceNotFoundException;
import com.payroll.attendance_leave_service.model.LeaveBalance;
import com.payroll.attendance_leave_service.model.LeaveRequest;
import com.payroll.attendance_leave_service.repository.LeaveBalanceRepository;
import com.payroll.attendance_leave_service.repository.LeaveRequestRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LeaveService {

    private final LeaveBalanceRepository leaveBalanceRepository;
    private final LeaveRequestRepository leaveRequestRepository;

    // Employee or HR applies leave
    public LeaveRequest requestLeave(LeaveRequest request, String role) {

        LeaveBalance balance = leaveBalanceRepository.findByEmployeeId(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Leave balance not found"));

        long daysBetween = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;

        int requestedDays = "Half Day".equalsIgnoreCase(request.getDayType()) ? 1 : (int) daysBetween;

        int availableLeaves = balance.getTotalLeaves() + balance.getCarryForward() - balance.getLeavesTaken();

        if (requestedDays > availableLeaves) {
            throw new InsufficientLeaveException("Not enough leaves available");
        }

        request.setDays(requestedDays);

        if ("HR".equalsIgnoreCase(role)) {
            // HR submitting leave for themselves → needs admin approval
            request.setStatus("PENDING_ADMIN");
            request.setNextApprover("ADMIN");
        } else {
            // Normal employee leave → HR approves
            request.setStatus("PENDING");
            request.setNextApprover("HR");
        }

        return leaveRequestRepository.save(request);
    }

    // Get all leaves of an employee
    public List<LeaveRequest> getEmployeeLeaves(String employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId);
    }

    // Get HR pending leaves (next approver = HR)
    public List<LeaveRequest> getPendingLeaves() {
        return leaveRequestRepository.findAll().stream()
                .filter(leave -> "PENDING".equalsIgnoreCase(leave.getStatus())
                        && "HR".equalsIgnoreCase(leave.getNextApprover()))
                .collect(Collectors.toList());
    }

    // Get leaves pending for a specific role (HR or ADMIN)
    public List<LeaveRequest> getPendingLeavesByRole(String role) {
        return leaveRequestRepository.findAll().stream()
                .filter(leave -> leave.getNextApprover() != null
                        && leave.getNextApprover().equalsIgnoreCase(role)
                        && leave.getStatus() != null
                        && (leave.getStatus().equalsIgnoreCase("PENDING") 
                            || leave.getStatus().equalsIgnoreCase("PENDING_" + role)))
                .toList();
    }

    public LeaveRequest updateLeaveStatus(String leaveId, String approverRole, String status) {
        LeaveRequest leave = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave not found"));

        status = status.toUpperCase();

        if ("HR".equalsIgnoreCase(approverRole)) {
            leave.setStatus(status);
            // After HR approval, next approver is ADMIN only if it was HR leave
            leave.setNextApprover(null);
        } else if ("ADMIN".equalsIgnoreCase(approverRole)) {
            if ("PENDING_ADMIN".equalsIgnoreCase(leave.getStatus())) {
                leave.setStatus(status);
                leave.setNextApprover(null);
            } else {
                throw new IllegalStateException("Admin can only approve HR leave requests");
            }
        }

        return leaveRequestRepository.save(leave);
    }
}
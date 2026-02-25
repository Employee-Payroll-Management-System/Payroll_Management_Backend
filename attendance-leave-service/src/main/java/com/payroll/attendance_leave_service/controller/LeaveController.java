package com.payroll.attendance_leave_service.controller;

import com.payroll.attendance_leave_service.model.LeaveBalance;
import com.payroll.attendance_leave_service.model.LeaveRequest;
import com.payroll.attendance_leave_service.repository.LeaveBalanceRepository;
import com.payroll.attendance_leave_service.service.LeaveService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leave")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class LeaveController {

    private final LeaveService leaveService;
    private final LeaveBalanceRepository leaveBalanceRepository;

    // ================== LEAVE BALANCE ==================
    @PostMapping("/balance/add")
    public LeaveBalance addLeaveBalance(@RequestBody LeaveBalance balance) {
        return leaveBalanceRepository.save(balance);
    }

    // ================== REQUEST LEAVE ==================
    // Employee or HR applies leave
    @PostMapping("/request/{role}")
    public LeaveRequest requestLeave(
            @RequestBody LeaveRequest request,
            @PathVariable String role) {
        // role = "EMPLOYEE" or "HR"
        return leaveService.requestLeave(request, role);
    }

    // ================== EMPLOYEE LEAVES ==================
    @GetMapping("/employee/{employeeId}")
    public List<LeaveRequest> getEmployeeLeaves(@PathVariable String employeeId) {
        return leaveService.getEmployeeLeaves(employeeId);
    }

    // ================== PENDING LEAVES ==================
    // All pending leaves (optional)
    @GetMapping("/pending")
    public List<LeaveRequest> getPendingLeaves() {
        return leaveService.getPendingLeaves();
    }

    // HR gets only leaves pending HR approval
    @GetMapping("/pending/hr")
    public List<LeaveRequest> getHrPendingLeaves() {
        return leaveService.getPendingLeavesByRole("HR");
    }

    // Admin gets only leaves pending Admin approval
    @GetMapping("/pending/admin")
    public List<LeaveRequest> getAdminPendingLeaves() {
        return leaveService.getPendingLeavesByRole("ADMIN");
    }

    // ================== UPDATE STATUS ==================
    // Approver updates status (HR or ADMIN)
    @PutMapping("/{leaveId}/status/{role}/{status}")
    public LeaveRequest updateLeaveStatus(
            @PathVariable String leaveId,
            @PathVariable String role, 
            @PathVariable String status) {
        return leaveService.updateLeaveStatus(leaveId, role, status);
    }
}
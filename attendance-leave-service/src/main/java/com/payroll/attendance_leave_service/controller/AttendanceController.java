package com.payroll.attendance_leave_service.controller;

import com.payroll.attendance_leave_service.model.Attendance;
import com.payroll.attendance_leave_service.model.Timesheet;
import com.payroll.attendance_leave_service.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    // Clock-In / Clock-Out (upsert)
    @PostMapping("/mark")
    public Attendance markAttendance(@RequestBody Attendance attendance) {
        return attendanceService.markAttendance(attendance);
    }

    // Get all attendance for employee
    @GetMapping("/{employeeId}")
    public List<Attendance> getAttendance(@PathVariable String employeeId) {
        return attendanceService.getAttendance(employeeId);
    }

    // Timesheet
    @GetMapping("/timesheet/{employeeId}")
    public List<Timesheet> getTimesheet(@PathVariable String employeeId) {
        return attendanceService.getTimesheet(employeeId);
    }

    // LOP calculation
    @GetMapping("/lop/{employeeId}/{workingDays}")
    public int getLOP(@PathVariable String employeeId, @PathVariable int workingDays) {
        return attendanceService.calculateLOP(employeeId, workingDays);
    }
}

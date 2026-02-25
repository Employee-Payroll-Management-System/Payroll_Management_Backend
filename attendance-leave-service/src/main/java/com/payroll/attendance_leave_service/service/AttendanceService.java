package com.payroll.attendance_leave_service.service;

import com.payroll.attendance_leave_service.model.Attendance;
import com.payroll.attendance_leave_service.model.Timesheet;
import com.payroll.attendance_leave_service.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public Attendance markAttendance(Attendance attendance) {
        // Check if attendance for today already exists
        Attendance existing = attendanceRepository
                .findByEmployeeIdAndDate(attendance.getEmployeeId(), attendance.getDate())
                .orElse(null);

        if (existing != null) {
            // Update checkIn or checkOut
            if (attendance.getCheckIn() != null) {
                existing.setCheckIn(attendance.getCheckIn());
            }
            if (attendance.getCheckOut() != null) {
                existing.setCheckOut(attendance.getCheckOut());
            }
            return attendanceRepository.save(existing);
        } else {
            // No record exists, create new
            return attendanceRepository.save(attendance);
        }
    }

    public List<Attendance> getAttendance(String employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId);
    }

    public List<Timesheet> getTimesheet(String employeeId) {
        List<Attendance> logs = attendanceRepository.findByEmployeeId(employeeId);
        return logs.stream().map(a -> {
            int hours = 0;
            if (a.getCheckIn() != null && a.getCheckOut() != null) {
                hours = (int) Duration.between(a.getCheckIn(), a.getCheckOut()).toHours();
            }
            return new Timesheet(a.getDate(), hours);
        }).collect(Collectors.toList());
    }

    public int calculateLOP(String employeeId, int totalWorkingDays) {
        int daysPresent = (int) attendanceRepository.findByEmployeeId(employeeId).stream()
                .map(Attendance::getDate)
                .distinct()
                .count();

        int lopDays = totalWorkingDays - daysPresent;
        return Math.max(lopDays, 0);
    }
}

package com.payroll.attendance_leave_service.model;

import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Timesheet {
    private LocalDate date;
    private int workingHours;
}

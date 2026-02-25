package com.payroll.payroll_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Payslip {

    private String employeeId;
    private String month;

    private Earnings earnings;
    private Deductions deductions;

    private double grossSalary;
    private double netSalary;
}
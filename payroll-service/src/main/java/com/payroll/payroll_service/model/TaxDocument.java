package com.payroll.payroll_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TaxDocument {

    private String employeeId;
    private String financialYear;

    private double grossSalary;
    private double professionalTax;
    private double standardDeduction;
    private double taxableIncome;

    private double incomeTax;
    private double healthEducationCess;
    private double totalTax;
}

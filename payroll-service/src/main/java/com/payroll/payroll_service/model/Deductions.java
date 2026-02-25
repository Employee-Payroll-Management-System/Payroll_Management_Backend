package com.payroll.payroll_service.model;

import lombok.Data;

@Data
public class Deductions {
    private double pf;
    private double professionalTax;
    private double tds;
}

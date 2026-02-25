package com.payroll.payroll_service.util;

public class TaxCalculator {

    public static double calculateTDS(double annualSalary) {

        if (annualSalary <= 250000) {
            return 0;
        } else if (annualSalary <= 500000) {
            return annualSalary * 0.05;
        } else if (annualSalary <= 1000000) {
            return annualSalary * 0.20;
        } else {
            return annualSalary * 0.30;
        }
    }
}
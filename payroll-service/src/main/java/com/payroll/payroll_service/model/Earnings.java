package com.payroll.payroll_service.model;

import lombok.Data;

@Data
public class Earnings {
    private double basic;
    private double hra;
    private double allowance;
}
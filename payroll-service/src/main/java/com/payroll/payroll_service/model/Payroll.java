package com.payroll.payroll_service.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "payrolls")
public class Payroll {

    @Id
    private String id;

    private String employeeId;
    private String month;

    private Earnings earnings;
    private Deductions deductions;

    private double grossSalary;
    private double netSalary;
}

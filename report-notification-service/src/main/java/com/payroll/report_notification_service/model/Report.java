package com.payroll.report_notification_service.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection = "reports")
@Data
public class Report {

    @Id
    private String id;

    private String employeeId;
    private String type; // PAYSLIP / TAX
    private String month;
    private String fileName;
    private LocalDateTime generatedAt;
}

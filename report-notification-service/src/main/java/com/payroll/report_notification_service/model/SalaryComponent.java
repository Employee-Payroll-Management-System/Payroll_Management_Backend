package com.payroll.report_notification_service.model;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "salary_components")
public class SalaryComponent {

    @Id
    private String id;

    private String name;
    private String type;     // Earning / Deduction
    private String calculation;
}

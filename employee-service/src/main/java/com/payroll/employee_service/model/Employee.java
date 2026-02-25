package com.payroll.employee_service.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    private String id;

    private String name;
    private String department;
    private String designation;  
    private String status;

    private String email;
    private String phone;

    private BankDetails bankDetails;

    private String panDocument;
    private String aadhaarDocument;
}

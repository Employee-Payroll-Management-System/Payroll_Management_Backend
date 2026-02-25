package com.payroll.employee_service.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankDetails {
    private String accountNumber;
    private String ifsc;
    private String bankName;
}
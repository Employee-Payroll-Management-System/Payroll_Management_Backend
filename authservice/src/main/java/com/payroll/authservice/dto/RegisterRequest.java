package com.payroll.authservice.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String employeeId;
    private String username;
    private String email;
    private String password;
    private String role;
    
}

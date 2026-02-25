package com.payroll.authservice.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    @GetMapping("/dashboard")
    public String employeeAccess() {
        return "Welcome Employee!";
    }
}

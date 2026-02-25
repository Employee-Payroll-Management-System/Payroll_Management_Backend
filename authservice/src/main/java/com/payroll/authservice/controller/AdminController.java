package com.payroll.authservice.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public String adminAccess() {
        return "Welcome Admin!";
    }
}
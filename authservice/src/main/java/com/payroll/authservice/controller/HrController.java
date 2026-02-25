
package com.payroll.authservice.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hr")
public class HrController {

    @GetMapping("/dashboard")
    public String hrAccess() {
        return "Welcome HR!";
    }
}

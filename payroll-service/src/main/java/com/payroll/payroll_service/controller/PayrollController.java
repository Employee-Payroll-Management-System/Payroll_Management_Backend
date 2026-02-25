package com.payroll.payroll_service.controller;

import com.payroll.payroll_service.model.Payroll;
import com.payroll.payroll_service.model.Payslip;
import com.payroll.payroll_service.model.TaxDocument;
import com.payroll.payroll_service.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/payroll")
@RequiredArgsConstructor
public class PayrollController {

    private final PayrollService payrollService;

    @PostMapping("/calculate")
    public Payslip calculatePayroll(@RequestBody Payroll payroll) {
        return payrollService.calculatePayroll(payroll);
    }

    // ✅ ADD THIS METHOD
    @GetMapping("/{employeeId}/{month}")
    public Payroll getPayroll(
            @PathVariable String employeeId,
            @PathVariable String month
    ) {
        return payrollService.getPayroll(employeeId, month);
    }
    @GetMapping("/tax/{employeeId}/{year}")
    public TaxDocument getTaxDocument(
            @PathVariable String employeeId,
            @PathVariable String year
    ) {
        return payrollService.generateTaxDocument(employeeId, year);
    }

}

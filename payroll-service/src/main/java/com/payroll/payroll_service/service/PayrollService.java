package com.payroll.payroll_service.service;

import com.payroll.payroll_service.model.*;
import com.payroll.payroll_service.repository.PayrollRepository;
import com.payroll.payroll_service.util.TaxCalculator;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayrollService {

    private final PayrollRepository payrollRepository;

    public Payslip calculatePayroll(Payroll payroll) {

        // Gross Salary
        double gross = payroll.getEarnings().getBasic()
                + payroll.getEarnings().getHra()
                + payroll.getEarnings().getAllowance();

        // Annual salary for tax
        double annualSalary = gross * 12;

        // Calculate TDS
        double tdsMonthly = TaxCalculator.calculateTDS(annualSalary) / 12;

        payroll.getDeductions().setTds(tdsMonthly);

        // Total deductions
        double totalDeductions =
                payroll.getDeductions().getPf()
                + payroll.getDeductions().getProfessionalTax()
                + payroll.getDeductions().getTds();

        double net = gross - totalDeductions;

        payroll.setGrossSalary(gross);
        payroll.setNetSalary(net);

        Payroll saved = payrollRepository.save(payroll);

        return new Payslip(
                saved.getEmployeeId(),
                saved.getMonth(),
                saved.getEarnings(),
                saved.getDeductions(),
                saved.getGrossSalary(),
                saved.getNetSalary()
        );
    }
    public Payroll getPayroll(String employeeId, String month) {
        return payrollRepository
                .findByEmployeeIdAndMonth(employeeId, month)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));
    }
    public TaxDocument generateTaxDocument(String employeeId, String financialYear) {

        List<Payroll> payrolls = payrollRepository.findByEmployeeId(employeeId);

        if (payrolls.isEmpty()) {
            throw new RuntimeException("No payroll records found");
        }

        // Assuming salary is same every month
        Payroll firstMonth = payrolls.get(0);

        double monthlyGross = firstMonth.getGrossSalary();
        double monthlyProfessionalTax = firstMonth.getDeductions().getProfessionalTax();
        double monthlyTds = firstMonth.getDeductions().getTds();

        // Annual calculations
        double totalGross = monthlyGross * 12;
        double totalProfessionalTax = monthlyProfessionalTax * 12;
        double totalTds = monthlyTds * 12;

        double standardDeduction = 50000;

        double taxableIncome = totalGross - totalProfessionalTax - standardDeduction;

        if (taxableIncome < 0) {
            taxableIncome = 0;
        }

        double incomeTax = TaxCalculator.calculateTDS(taxableIncome);
        double cess = incomeTax * 0.04;
        double totalTax = incomeTax + cess;

        return new TaxDocument(
                employeeId,
                financialYear,
                totalGross,
                totalProfessionalTax,
                standardDeduction,
                taxableIncome,
                incomeTax,
                cess,
                totalTax
        );
    }

    }


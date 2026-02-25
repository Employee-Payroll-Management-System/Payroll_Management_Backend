package com.payroll.report_notification_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payroll.report_notification_service.model.Department;
import com.payroll.report_notification_service.model.Notification;
import com.payroll.report_notification_service.model.SalaryComponent;
import com.payroll.report_notification_service.model.TaxSlab;
import com.payroll.report_notification_service.service.DepartmentService;
import com.payroll.report_notification_service.service.NotificationService;
import com.payroll.report_notification_service.service.SalaryComponentService;
import com.payroll.report_notification_service.service.TaxSlabService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/config")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ConfigurationController {

    private final SalaryComponentService salaryService;
    private final TaxSlabService taxService;
    private final DepartmentService departmentService;
    private final NotificationService notificationService;

    // -------- SALARY COMPONENTS --------
    @PostMapping("/salary")
    public SalaryComponent saveSalary(@RequestBody SalaryComponent component) {
        return salaryService.save(component);
    }

    @GetMapping("/salary")
    public List<SalaryComponent> getSalary() {
        return salaryService.getAll();
    }

    @DeleteMapping("/salary/{id}")
    public void deleteSalary(@PathVariable String id) {
        salaryService.delete(id);
    }

    // -------- TAX SLABS --------
    @PostMapping("/tax")
    public TaxSlab saveTax(@RequestBody TaxSlab slab) {
        return taxService.save(slab);
    }

    @GetMapping("/tax")
    public List<TaxSlab> getTax() {
        return taxService.getAll();
    }

    @DeleteMapping("/tax/{id}")
    public void deleteTax(@PathVariable String id) {
        taxService.delete(id);
    }

    // -------- DEPARTMENTS --------
    @PostMapping("/department")
    public Department saveDept(@RequestBody Department dept) {
        return departmentService.save(dept);
    }

    @GetMapping("/department")
    public List<Department> getDept() {
        return departmentService.getAll();
    }

    @DeleteMapping("/department/{id}")
    public void deleteDept(@PathVariable String id) {
        departmentService.delete(id);
    }

    // -------- NOTIFICATIONS --------
    @PostMapping("/notification")
    public Notification saveNotification(@RequestBody Notification notification) {
        return notificationService.save(notification);
    }

    @GetMapping("/notification")
    public List<Notification> getNotifications() {
        return notificationService.getAll();
    }
}

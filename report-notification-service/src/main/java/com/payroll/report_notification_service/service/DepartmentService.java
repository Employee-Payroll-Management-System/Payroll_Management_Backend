package com.payroll.report_notification_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.payroll.report_notification_service.model.Department;
import com.payroll.report_notification_service.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository repository;

    public Department save(Department dept) {
        return repository.save(dept);
    }

    public List<Department> getAll() {
        return repository.findAll();
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
package com.payroll.report_notification_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.payroll.report_notification_service.model.SalaryComponent;
import com.payroll.report_notification_service.repository.SalaryComponentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SalaryComponentService {

    private final SalaryComponentRepository repository;

    public SalaryComponent save(SalaryComponent component) {
        return repository.save(component);
    }

    public List<SalaryComponent> getAll() {
        return repository.findAll();
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}

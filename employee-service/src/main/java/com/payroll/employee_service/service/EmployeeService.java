package com.payroll.employee_service.service;

import com.payroll.employee_service.model.Employee;
import com.payroll.employee_service.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repository;

    // ✅ This method must exist
    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    public Employee getEmployeeById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    public Employee updateEmployee(String id, Employee updated) {
        Employee emp = getEmployeeById(id);

        emp.setName(updated.getName());
        emp.setDepartment(updated.getDepartment());
        emp.setDesignation(updated.getDesignation()); // ✅
        emp.setStatus(updated.getStatus());           // ✅
        emp.setEmail(updated.getEmail());
        emp.setPhone(updated.getPhone());
        emp.setBankDetails(updated.getBankDetails());
        emp.setPanDocument(updated.getPanDocument());
        emp.setAadhaarDocument(updated.getAadhaarDocument());

        return repository.save(emp);
    }


    public void deleteEmployee(String id) {
        repository.deleteById(id);
    }
}
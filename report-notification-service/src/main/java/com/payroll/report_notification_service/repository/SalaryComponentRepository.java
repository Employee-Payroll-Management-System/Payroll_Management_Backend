package com.payroll.report_notification_service.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.payroll.report_notification_service.model.SalaryComponent;

@Repository
public interface SalaryComponentRepository extends MongoRepository<SalaryComponent, String> {

    // Find all by type (Earning / Deduction)
    List<SalaryComponent> findByType(String type);

    // Check if component already exists
    boolean existsByName(String name);

}

package com.payroll.payroll_service.repository;
import com.payroll.payroll_service.model.Payroll;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PayrollRepository extends MongoRepository<Payroll, String> {

    Optional<Payroll> findByEmployeeIdAndMonth(String employeeId, String month);
    List<Payroll> findByEmployeeId(String employeeId);

}

package com.payroll.attendance_leave_service.repository;

import com.payroll.attendance_leave_service.model.LeaveBalance;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface LeaveBalanceRepository extends MongoRepository<LeaveBalance, String> {
    Optional<LeaveBalance> findByEmployeeId(String employeeId);
}

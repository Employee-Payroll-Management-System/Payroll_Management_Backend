package com.payroll.attendance_leave_service.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "leave_balance")
public class LeaveBalance {
    @Id
    private String id;
    private String employeeId;
    private int totalLeaves;     // Annual entitlement
    private int leavesTaken;
    private int carryForward;    // Leaves carried from previous year
}

package com.payroll.attendance_leave_service.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "leave_request")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveRequest {

    @Id
    private String id;

    private String employeeId;
    private String employeeName;
    private Integer days; 

    private String leaveType;
    private String dayType;

    private LocalDate startDate;
    private LocalDate endDate;

    private String reason;

    private String status;
    private String nextApprover; 
}

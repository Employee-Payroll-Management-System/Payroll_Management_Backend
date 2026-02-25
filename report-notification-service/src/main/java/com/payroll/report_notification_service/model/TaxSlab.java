package com.payroll.report_notification_service.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "tax_slabs")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaxSlab {

    @Id
    private String id;

    private double fromAmount;
    private double toAmount;
    private double taxRate;  // store as number (5 instead of "5%")
}

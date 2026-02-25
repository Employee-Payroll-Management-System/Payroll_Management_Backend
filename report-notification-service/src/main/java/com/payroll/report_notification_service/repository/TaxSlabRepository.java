package com.payroll.report_notification_service.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.payroll.report_notification_service.model.TaxSlab;

@Repository
public interface TaxSlabRepository extends MongoRepository<TaxSlab, String> {

    // Find tax slab for a salary range
    Optional<TaxSlab> findByFromAmountLessThanEqualAndToAmountGreaterThanEqual(
            double salary1, double salary2
    );

}
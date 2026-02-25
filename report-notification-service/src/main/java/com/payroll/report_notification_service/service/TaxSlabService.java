package com.payroll.report_notification_service.service;

import org.springframework.stereotype.Service;

import com.payroll.report_notification_service.model.TaxSlab;
import com.payroll.report_notification_service.repository.TaxSlabRepository;
import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaxSlabService {

    private final TaxSlabRepository repository;

    public TaxSlab save(TaxSlab slab) {
        return repository.save(slab);
    }

    public List<TaxSlab> getAll() {
        return repository.findAll();
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}

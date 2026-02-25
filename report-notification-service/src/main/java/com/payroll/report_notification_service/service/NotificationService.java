package com.payroll.report_notification_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.payroll.report_notification_service.model.Notification;
import com.payroll.report_notification_service.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository repository;

    public Notification save(Notification notification) {
        return repository.save(notification);
    }

    public List<Notification> getAll() {
        return repository.findAll();
    }
}

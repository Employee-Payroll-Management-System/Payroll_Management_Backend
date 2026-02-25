package com.payroll.report_notification_service.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.payroll.report_notification_service.model.Notification;

@Repository
public interface NotificationRepository
        extends MongoRepository<Notification, String> {

    List<Notification> findByAudience(String audience);
}

package com.example.Notification_Service.notification_service.repository;

//import com.codingshuttle.linkedInProject.notification_service.entity.Notification;
import com.example.Notification_Service.notification_service.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}

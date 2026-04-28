package com.snist.vehiclerentalsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snist.vehiclerentalsystem.model.Notification;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    // Get notifications of user
    List<Notification> findByUserId(long userId);

    // Get unread notifications
    List<Notification> findByIsRead(boolean isRead);
}
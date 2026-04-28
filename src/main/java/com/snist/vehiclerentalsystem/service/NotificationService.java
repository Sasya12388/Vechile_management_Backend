package com.snist.vehiclerentalsystem.service;

import java.util.List;
import com.snist.vehiclerentalsystem.model.Notification;

public interface NotificationService {
    List<Notification> getNotificationsByUser(long userId);
    void markAsRead(long id);
}
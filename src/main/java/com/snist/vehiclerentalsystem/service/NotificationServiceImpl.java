package com.snist.vehiclerentalsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.snist.vehiclerentalsystem.model.Notification;
import com.snist.vehiclerentalsystem.repository.NotificationRepository;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository repo;

    @Override
    public List<Notification> getNotificationsByUser(long userId) {
        return repo.findByUserId(userId);
    }

    @Override
    public void markAsRead(long id) {
        Notification n = repo.findById(id).orElseThrow();
        n.setRead(true);
        repo.save(n);
    }
}
package com.snist.vehiclerentalsystem.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.snist.vehiclerentalsystem.model.Notification;
import com.snist.vehiclerentalsystem.service.NotificationService;
@RestController
@RequestMapping("/notifications")
@CrossOrigin
public class NotificationController {

    @Autowired
    private NotificationService service;

    // Get User Notifications
    @GetMapping("/{userId}")
    public ResponseEntity<List<Notification>> getUserNotifications(@PathVariable long userId) {
        return ResponseEntity.ok(service.getNotificationsByUser(userId));
    }

    // Mark as Read
    @PutMapping("/{id}/read")
    public ResponseEntity<String> markAsRead(@PathVariable long id) {
        service.markAsRead(id);
        return ResponseEntity.ok("Notification marked as read");
    }
}
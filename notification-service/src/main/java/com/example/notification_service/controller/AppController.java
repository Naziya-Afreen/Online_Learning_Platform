package com.example.notification_service.controller;

import com.example.notification_service.model.Notification;
import com.example.notification_service.service.NotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notifications")
public class AppController {

	@Autowired
    private NotificationService notificationService;

	@GetMapping
	public List<Notification> getAll() {
	    return notificationService.getAllNotifications();
	}

  
    @PostMapping
    public Notification create(@RequestBody Notification notification) {
        return notificationService.createNotification(notification);
    }

    @GetMapping("/user/{userId}")
    public List<Notification> getByUser(@PathVariable Long userId) {
        return notificationService.getUserNotifications(userId);
    }

    @PutMapping("/{id}/read")
    public Optional<Notification> markAsRead(@PathVariable Long id) {
        return notificationService.markAsRead(id);
    }
}

package com.example.notification_service.service;



import com.example.notification_service.model.Notification;
import com.example.notification_service.repository.NotificationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificationService {

	@Autowired
    private NotificationRepository repository;
	
	public List<Notification> getAllNotifications() {
	    return repository.findAll();
	}


    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public Notification createNotification(Notification notification) {
        return repository.save(notification);
    }

    public List<Notification> getUserNotifications(Long userId) {
        return repository.findByUserId(userId);
    }

    public Optional<Notification> markAsRead(Long id) {
        return repository.findById(id).map(notification -> {
            notification.setIsRead(true);
            return repository.save(notification);
        });
    }
}

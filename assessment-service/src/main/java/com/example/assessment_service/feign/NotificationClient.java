package com.example.assessment_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.assessment_service.dto.Notification;



@FeignClient(name = "notification-service", url = "http://localhost:5555/api/notifications")
public interface NotificationClient {

    @PostMapping
    Notification createNotification(@RequestBody Notification notification);
}

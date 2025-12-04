package com.example.notification.controller;

import com.example.notification.service.NotificationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/simple")
    public String notifySimple(@RequestBody NotifyRequest request) {
        notificationService.sendViaChannel("email", request.user(), request.message());
        return "Simple notification sent";
    }

    @PostMapping("/all")
    public String notifyAll(@RequestBody NotifyRequest request) {
        notificationService.sendToAllActive(request.user(), request.message());
        return "Notifications sent to all active channels";
    }
}

record NotifyRequest(String user, String message) {}
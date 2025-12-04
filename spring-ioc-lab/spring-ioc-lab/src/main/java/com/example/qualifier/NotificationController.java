package com.example.qualifier;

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

    @PostMapping("/email")
    public String notifyEmail(@RequestBody NotifyRequest request) {
        notificationService.notifyByEmail(request.user(), request.message());
        return "Email sent";
    }

    @PostMapping("/sms")
    public String notifySms(@RequestBody NotifyRequest request) {
        notificationService.notifyBySms(request.user(), request.message());
        return "SMS sent";
    }
}

record NotifyRequest(String user, String message) {}
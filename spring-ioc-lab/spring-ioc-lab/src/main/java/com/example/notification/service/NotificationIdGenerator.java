package com.example.notification.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope("prototype")
public class NotificationIdGenerator {
    private final String id = UUID.randomUUID().toString();

    public String generateId() {
        return id;
    }
}
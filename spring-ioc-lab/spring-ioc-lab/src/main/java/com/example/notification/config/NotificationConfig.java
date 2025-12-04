package com.example.notification.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class NotificationConfig {

    @Bean
    public List<String> activeChannels() {
        return List.of("email", "sms", "push"); // All active; change to test
    }
}
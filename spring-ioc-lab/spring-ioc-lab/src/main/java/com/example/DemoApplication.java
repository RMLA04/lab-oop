package com.example;

import com.example.ioc.NotificationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.di.OrderService;

@SpringBootApplication(scanBasePackages = "com.example")
public class DemoApplication implements CommandLineRunner {

    private final NotificationService notificationService;
    private final OrderService orderService; // Add this

    public DemoApplication(NotificationService notificationService, OrderService orderService) {
        this.notificationService = notificationService;
        this.orderService = orderService;
    }

    // ... main method ...

    @Override
    public void run(String... args) {
        notificationService.notifyUser("user@example.com", "Welcome from Spring!");
        orderService.placeOrder("user@example.com", 100); // Add this test
    }
}
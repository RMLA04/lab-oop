package com.example.manual;

public class ManualWiringMain {
    public static void main(String[] args) {
        // Instantiate EmailMessageSender
        MessageSender emailSender = new EmailMessageSender();
        // Pass it into NotificationService via constructor
        NotificationService notificationService = new NotificationService(emailSender);
        // Call notifyUser
        notificationService.notifyUser("user@example.com", "Welcome!");
    }
}
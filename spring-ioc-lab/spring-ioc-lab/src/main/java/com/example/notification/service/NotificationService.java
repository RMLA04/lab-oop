package com.example.notification.service;

import com.example.notification.sender.MessageSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class NotificationService {

    private final Map<String, MessageSender> senders; // Map for all qualified senders
    private final List<String> activeChannels;
    private final ApplicationContext context; // To get prototype beans

    @Autowired
    public NotificationService(
            @Qualifier("email") MessageSender emailSender,
            @Qualifier("sms") MessageSender smsSender,
            @Qualifier("push") MessageSender pushSender,
            List<String> activeChannels,
            ApplicationContext context
    ) {
        this.senders = Map.of(
                "email", emailSender,
                "sms", smsSender,
                "push", pushSender
        );
        this.activeChannels = activeChannels;
        this.context = context;
    }

    public void sendViaChannel(String channel, String user, String message) {
        if (activeChannels.contains(channel)) {
            NotificationIdGenerator idGen = context.getBean(NotificationIdGenerator.class); // New ID each time
            MessageSender sender = senders.get(channel);
            sender.send(user, message);
            System.out.println("Channel: " + channel + ", ID: " + idGen.generateId() + ", User: " + user + ", Message: " + message);
        } else {
            System.out.println("Channel " + channel + " not active");
        }
    }

    public void sendToAllActive(String user, String message) {
        for (String channel : activeChannels) {
            sendViaChannel(channel, user, message);
        }
    }
}
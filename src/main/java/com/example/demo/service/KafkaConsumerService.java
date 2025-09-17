package com.example.demo.service;

import com.example.demo.model.Notification;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final NotificationService notificationService;

    public KafkaConsumerService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "taskEvents", groupId = "task-group")
    public void listen(String message) {
        if (message.startsWith("Task created: ")) {
            String taskId = message.substring("Task created: ".length());
            Notification notification = new Notification("New task created with ID: " + taskId, 1L);
            notificationService.createNotification(notification);
        }
    }
}
package com.example.demo.repository;

import com.example.demo.model.Notification;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class NotificationRepository {
    private Map<Long, Notification> notifications = new HashMap<>();
    private Long nextId = 1L;

    public List<Notification> findAllByUserId(Long userId) {
        return notifications.values().stream()
                .filter(notification -> notification.getUserId().equals(userId))
                .toList();
    }

    public List<Notification> findPendingByUserId(Long userId) {
        return notifications.values().stream()
                .filter(notification -> notification.getUserId().equals(userId) && !notification.isRead())
                .toList();
    }

    public Notification save(Notification notification) {
        notification.setId(nextId++);
        notifications.put(notification.getId(), notification);
        return notification;
    }
}

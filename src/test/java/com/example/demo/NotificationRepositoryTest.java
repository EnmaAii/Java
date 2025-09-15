package com.example.demo.repository;

import com.example.demo.model.Notification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NotificationRepositoryTest {

    private NotificationRepository notificationRepository;

    @BeforeEach
    void setUp() {
        notificationRepository = new NotificationRepository();
    }

    @Test
    void save_Notification() {
        // Arrange
        Notification notification = new Notification("Test Message", 1L);

        // Act
        Notification savedNotification = notificationRepository.save(notification);

        // Assert
        assertNotNull(savedNotification.getId());
        assertEquals("Test Message", savedNotification.getMessage());
        assertFalse(savedNotification.isRead());
    }

    @Test
    void findAllByUserId() {
        // Arrange
        Notification notif1 = new Notification("Message 1", 1L);
        Notification notif2 = new Notification("Message 2", 2L);
        Notification notif3 = new Notification("Message 3", 1L);

        notificationRepository.save(notif1);
        notificationRepository.save(notif2);
        notificationRepository.save(notif3);

        // Act
        List<Notification> result = notificationRepository.findAllByUserId(1L);

        // Assert
        assertEquals(2, result.size());
    }

    @Test
    void findPendingByUserId() {
        // Arrange
        Notification notif1 = new Notification("Message 1", 1L);
        Notification notif2 = new Notification("Message 2", 1L);
        notif2.setRead(true);
        Notification notif3 = new Notification("Message 3", 2L);

        notificationRepository.save(notif1);
        notificationRepository.save(notif2);
        notificationRepository.save(notif3);

        // Act
        List<Notification> result = notificationRepository.findPendingByUserId(1L);

        // Assert
        assertEquals(1, result.size());
        assertEquals("Message 1", result.get(0).getMessage());
    }
}
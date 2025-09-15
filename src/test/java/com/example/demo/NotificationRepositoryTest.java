package com.example.demo;

import com.example.demo.model.Notification;
import com.example.demo.repository.NotificationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
public class NotificationRepositoryTest {

    @Autowired
    private NotificationRepository notificationRepository;

    @Test
    public void testFindByUserId() {
        // Given
        Notification notification = createTestNotification("Test message", 1L);
        notificationRepository.save(notification);

        // When
        List<Notification> result = notificationRepository.findByUserId(1L);

        // Then
        assertEquals(1, result.size());
        assertEquals("Test message", result.get(0).getMessage());
        assertEquals(1L, result.get(0).getUserId());
    }

    @Test
    public void testFindByUserIdAndIsReadFalse() {
        // Given
        Notification notification1 = createTestNotification("Unread message", 1L);
        Notification notification2 = createTestNotification("Read message", 1L);
        notification2.setRead(true);

        notificationRepository.save(notification1);
        notificationRepository.save(notification2);

        // When
        List<Notification> result = notificationRepository.findByUserIdAndIsReadFalse(1L);

        // Then
        assertEquals(1, result.size());
        assertEquals("Unread message", result.get(0).getMessage());
        assertFalse(result.get(0).isRead());
    }

    @Test
    public void testSaveNotification() {
        // Given
        Notification notification = createTestNotification("Test message", 1L);

        // When
        Notification savedNotification = notificationRepository.save(notification);

        // Then
        assertNotNull(savedNotification.getId());
        assertEquals("Test message", savedNotification.getMessage());
        assertEquals(1L, savedNotification.getUserId());
        assertFalse(savedNotification.isRead());
    }

    private Notification createTestNotification(String message, Long userId) {
        return new Notification(message, userId);
    }
}
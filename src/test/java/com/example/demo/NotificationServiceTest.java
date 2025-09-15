package com.example.demo;

import com.example.demo.model.Notification;
import com.example.demo.repository.NotificationRepository;
import com.example.demo.service.NotificationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    public void testGetAllNotificationsByUserId() {
        // Given
        Notification notification1 = createTestNotification("Message 1", 1L);
        Notification notification2 = createTestNotification("Message 2", 1L);
        List<Notification> expectedNotifications = Arrays.asList(notification1, notification2);

        when(notificationRepository.findByUserId(1L)).thenReturn(expectedNotifications);

        // When
        List<Notification> result = notificationService.getAllNotificationsByUserId(1L);

        // Then
        assertEquals(2, result.size());
        verify(notificationRepository, times(1)).findByUserId(1L);
    }

    @Test
    public void testGetPendingNotificationsByUserId() {
        // Given
        Notification notification1 = createTestNotification("Unread message", 1L);
        List<Notification> expectedNotifications = Arrays.asList(notification1);

        when(notificationRepository.findByUserIdAndIsReadFalse(1L)).thenReturn(expectedNotifications);

        // When
        List<Notification> result = notificationService.getPendingNotificationsByUserId(1L);

        // Then
        assertEquals(1, result.size());
        verify(notificationRepository, times(1)).findByUserIdAndIsReadFalse(1L);
    }

    @Test
    public void testCreateNotification() {
        // Given
        Notification notificationToSave = createTestNotification("Test message", 1L);
        Notification savedNotification = createTestNotification("Test message", 1L);
        savedNotification.setId(1L);

        when(notificationRepository.save(notificationToSave)).thenReturn(savedNotification);

        // When
        Notification result = notificationService.createNotification(notificationToSave);

        // Then
        assertEquals(1L, result.getId());
        assertEquals("Test message", result.getMessage());
        verify(notificationRepository, times(1)).save(notificationToSave);
    }

    private Notification createTestNotification(String message, Long userId) {
        return new Notification(message, userId);
    }
}
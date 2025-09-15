package com.example.demo.service;

import com.example.demo.model.Notification;
import com.example.demo.repository.NotificationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    void getAllNotificationsByUserId() {
        // Arrange
        Notification notif1 = new Notification("Message 1", 1L);
        Notification notif2 = new Notification("Message 2", 1L);
        List<Notification> expectedNotifications = Arrays.asList(notif1, notif2);

        when(notificationRepository.findAllByUserId(1L)).thenReturn(expectedNotifications);

        // Act
        List<Notification> result = notificationService.getAllNotificationsByUserId(1L);

        // Assert
        assertEquals(2, result.size());
        verify(notificationRepository, times(1)).findAllByUserId(1L);
    }

    @Test
    void getPendingNotificationsByUserId() {
        // Arrange
        Notification notif1 = new Notification("Message 1", 1L);
        Notification notif2 = new Notification("Message 2", 1L);
        List<Notification> expectedNotifications = Arrays.asList(notif1, notif2);

        when(notificationRepository.findPendingByUserId(1L)).thenReturn(expectedNotifications);

        // Act
        List<Notification> result = notificationService.getPendingNotificationsByUserId(1L);

        // Assert
        assertEquals(2, result.size());
        verify(notificationRepository, times(1)).findPendingByUserId(1L);
    }

    @Test
    void createNotification() {
        // Arrange
        Notification notificationToSave = new Notification("New Message", 1L);
        Notification savedNotification = new Notification("New Message", 1L);
        savedNotification.setId(1L);

        when(notificationRepository.save(any(Notification.class))).thenReturn(savedNotification);


        // Act
        Notification result = notificationService.createNotification(notificationToSave);

        // Assert
        assertNotNull(result.getId());
        assertEquals("New Message", result.getMessage());
        verify(notificationRepository, times(1)).save(notificationToSave);
    }
}
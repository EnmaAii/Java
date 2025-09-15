package com.example.demo;

import com.example.demo.model.Notification;
import com.example.demo.repository.NotificationRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MSSQLServerContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class NotificationRepositoryTest {

    @Container
    public static MSSQLServerContainer<?> sqlServerContainer =
            new MSSQLServerContainer<>(DockerImageName.parse("mcr.microsoft.com/mssql/server:2019-latest"))
                    .acceptLicense();

    @DynamicPropertySource
    static void dynamicProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", sqlServerContainer::getJdbcUrl);
        registry.add("spring.datasource.username", sqlServerContainer::getUsername);
        registry.add("spring.datasource.password", sqlServerContainer::getPassword);
        registry.add("spring.datasource.driver-class-name", () -> "com.microsoft.sqlserver.jdbc.SQLServerDriver");
    }

    @Autowired
    private NotificationRepository notificationRepository;

    @Test
    public void testSaveNotification() {
        Notification notification = new Notification("Test message", 1L);
        Notification savedNotification = notificationRepository.saveAndFlush(notification);

        assertNotNull(savedNotification.getId());
        assertEquals("Test message", savedNotification.getMessage());
        assertEquals(1L, savedNotification.getUserId());
        assertFalse(savedNotification.isRead());
    }

    @Test
    public void testFindByUserId() {
        Notification notification = new Notification("Test message", 1L);
        notificationRepository.saveAndFlush(notification);

        List<Notification> result = notificationRepository.findByUserId(1L);

        assertEquals(1, result.size());
        assertEquals("Test message", result.get(0).getMessage());
        assertEquals(1L, result.get(0).getUserId());
    }

    @Test
    public void testFindByUserIdAndIsReadFalse() {
        Notification notification1 = new Notification("Unread message", 1L);
        Notification notification2 = new Notification("Read message", 1L);
        notification2.setRead(true);

        notificationRepository.saveAndFlush(notification1);
        notificationRepository.saveAndFlush(notification2);

        List<Notification> result = notificationRepository.findByUserIdAndIsReadFalse(1L);

        assertEquals(1, result.size());
        assertEquals("Unread message", result.get(0).getMessage());
        assertFalse(result.get(0).isRead());
    }
}

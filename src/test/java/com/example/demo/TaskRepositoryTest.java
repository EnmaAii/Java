package com.example.demo;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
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

import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TaskRepositoryTest {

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
    private TaskRepository taskRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    public void testFindByIsDeletedFalse() {
        Task task1 = new Task("Task 1", LocalDate.now().plusDays(1), 1L);
        Task task2 = new Task("Task 2", LocalDate.now().plusDays(1), 1L);
        task2.setDeleted(true);

        taskRepository.saveAndFlush(task1);
        taskRepository.saveAndFlush(task2);

        List<Task> result = taskRepository.findByIsDeletedFalse();

        assertEquals(1, result.size());
        assertEquals("Task 1", result.get(0).getDescription());
        assertFalse(result.get(0).isDeleted());
    }

    @Test
    public void testFindByUserIdAndIsDeletedFalse() {
        Task task1 = new Task("Task 1", LocalDate.now().plusDays(1), 1L);
        Task task2 = new Task("Task 2", LocalDate.now().plusDays(1), 2L);

        taskRepository.saveAndFlush(task1);
        taskRepository.saveAndFlush(task2);

        List<Task> result = taskRepository.findByUserIdAndIsDeletedFalse(1L);

        assertEquals(1, result.size());
        assertEquals("Task 1", result.get(0).getDescription());
        assertEquals(1L, result.get(0).getUserId());
    }

    @Test
    public void testMarkAsDeleted() {
        Task task = new Task("Task to delete", LocalDate.now().plusDays(1), 1L);
        task = taskRepository.saveAndFlush(task);
        assertFalse(task.isDeleted());

        taskRepository.markAsDeleted(task.getId());
        entityManager.flush();
        entityManager.clear();

        Task updatedTask = taskRepository.findById(task.getId()).orElseThrow();
        assertTrue(updatedTask.isDeleted());
    }
}

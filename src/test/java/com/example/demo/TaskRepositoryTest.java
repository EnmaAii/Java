package com.example.demo;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
public class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    public void testFindByIsDeletedFalse() {
        // Given
        Task task1 = createTestTask("Task 1", 1L);
        Task task2 = createTestTask("Task 2", 1L);
        task2.setDeleted(true);

        taskRepository.save(task1);
        taskRepository.save(task2);

        // When
        List<Task> result = taskRepository.findByIsDeletedFalse();

        // Then
        assertEquals(1, result.size());
        assertEquals("Task 1", result.get(0).getDescription());
        assertFalse(result.get(0).isDeleted());
    }

    @Test
    public void testFindByUserIdAndIsDeletedFalse() {
        // Given
        Task task1 = createTestTask("Task 1", 1L);
        Task task2 = createTestTask("Task 2", 2L);

        taskRepository.save(task1);
        taskRepository.save(task2);

        // When
        List<Task> result = taskRepository.findByUserIdAndIsDeletedFalse(1L);

        // Then
        assertEquals(1, result.size());
        assertEquals("Task 1", result.get(0).getDescription());
        assertEquals(1L, result.get(0).getUserId());
    }

    @Test
    public void testMarkAsDeleted() {
        // Given
        Task task = createTestTask("Task to delete", 1L);
        task = taskRepository.save(task);
        assertFalse(task.isDeleted());

        // When
        taskRepository.markAsDeleted(task.getId());

        // Очищаем полностью контекст persistence
        entityManager.clear();

        // Получаем свежий экземпляр из БД
        Task updatedTask = taskRepository.findById(task.getId()).orElseThrow();

        // Then
        assertTrue(updatedTask.isDeleted());
    }

    private Task createTestTask(String description, Long userId) {
        Task task = new Task(description, LocalDate.now().plusDays(1), userId);
        task.setCreationDate(LocalDate.now());
        return task;
    }
}
package com.example.demo.repository;

import com.example.demo.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskRepositoryTest {

    private TaskRepository taskRepository;

    @BeforeEach
    void setUp() {
        taskRepository = new TaskRepository();
    }

    @Test
    void save_Task() {
        // Arrange
        Task task = new Task("Test Task", LocalDate.now().plusDays(1), 1L);

        // Act
        Task savedTask = taskRepository.save(task);

        // Assert
        assertNotNull(savedTask.getId());
        assertEquals("Test Task", savedTask.getDescription());
        assertNotNull(savedTask.getCreationDate());
        assertFalse(savedTask.isDeleted());
    }

    @Test
    void findAll_ExcludesDeleted() {
        // Arrange
        Task task1 = new Task("Task 1", LocalDate.now().plusDays(1), 1L);
        Task task2 = new Task("Task 2", LocalDate.now().plusDays(2), 1L);
        task2.setDeleted(true);

        taskRepository.save(task1);
        taskRepository.save(task2);

        // Act
        List<Task> result = taskRepository.findAll();

        // Assert
        assertEquals(1, result.size());
        assertEquals("Task 1", result.get(0).getDescription());
    }

    @Test
    void findPendingByUserId() {
        // Arrange
        Task task1 = new Task("Task 1", LocalDate.now().plusDays(1), 1L);
        Task task2 = new Task("Task 2", LocalDate.now().plusDays(2), 2L);
        Task task3 = new Task("Task 3", LocalDate.now().plusDays(3), 1L);
        task3.setDeleted(true);

        taskRepository.save(task1);
        taskRepository.save(task2);
        taskRepository.save(task3);

        // Act
        List<Task> result = taskRepository.findPendingByUserId(1L);

        // Assert
        assertEquals(1, result.size());
        assertEquals("Task 1", result.get(0).getDescription());
    }

    @Test
    void markAsDeleted() {
        // Arrange
        Task task = new Task("Test Task", LocalDate.now().plusDays(1), 1L);
        Task savedTask = taskRepository.save(task);

        // Act
        taskRepository.markAsDeleted(savedTask.getId());

        // Assert
        List<Task> allTasks = taskRepository.findAll();
        assertEquals(0, allTasks.size());
    }
}
package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void getAllTasks() {
        // Arrange
        Task task1 = new Task("Task 1", LocalDate.now().plusDays(1), 1L);
        Task task2 = new Task("Task 2", LocalDate.now().plusDays(2), 1L);
        List<Task> expectedTasks = Arrays.asList(task1, task2);

        when(taskRepository.findAll()).thenReturn(expectedTasks);

        // Act
        List<Task> result = taskService.getAllTasks();

        // Assert
        assertEquals(2, result.size());
        verify(taskRepository, times(1)).findAll();
    }

    @Test
    void getPendingTasksByUserId() {
        // Arrange
        Task task1 = new Task("Task 1", LocalDate.now().plusDays(1), 1L);
        Task task2 = new Task("Task 2", LocalDate.now().plusDays(2), 1L);
        List<Task> expectedTasks = Arrays.asList(task1, task2);

        when(taskRepository.findPendingByUserId(1L)).thenReturn(expectedTasks);

        // Act
        List<Task> result = taskService.getPendingTasksByUserId(1L);

        // Assert
        assertEquals(2, result.size());
        verify(taskRepository, times(1)).findPendingByUserId(1L);
    }

    @Test
    void createTask() {
        // Arrange
        Task taskToSave = new Task("New Task", LocalDate.now().plusDays(1), 1L);
        Task savedTask = new Task("New Task", LocalDate.now().plusDays(1), 1L);
        savedTask.setId(1L);

        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        // Act
        Task result = taskService.createTask(taskToSave);

        // Assert
        assertNotNull(result.getId());
        assertEquals("New Task", result.getDescription());
        verify(taskRepository, times(1)).save(taskToSave);
    }

    @Test
    void deleteTask() {
        // Arrange
        Long taskId = 1L;

        // Act
        taskService.deleteTask(taskId);

        // Assert
        verify(taskRepository, times(1)).markAsDeleted(taskId);
    }
}
package com.example.demo;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import com.example.demo.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    public void testGetAllTasks() {
        // Given
        Task task1 = createTestTask("Task 1", 1L);
        Task task2 = createTestTask("Task 2", 2L);
        List<Task> expectedTasks = Arrays.asList(task1, task2);

        when(taskRepository.findByIsDeletedFalse()).thenReturn(expectedTasks);

        // When
        List<Task> result = taskService.getAllTasks();

        // Then
        assertEquals(2, result.size());
        verify(taskRepository, times(1)).findByIsDeletedFalse();
    }

    @Test
    public void testGetPendingTasksByUserId() {
        // Given
        Task task1 = createTestTask("Task 1", 1L);
        Task task2 = createTestTask("Task 2", 1L);
        List<Task> expectedTasks = Arrays.asList(task1, task2);

        when(taskRepository.findByUserIdAndIsDeletedFalse(1L)).thenReturn(expectedTasks);

        // When
        List<Task> result = taskService.getPendingTasksByUserId(1L);

        // Then
        assertEquals(2, result.size());
        verify(taskRepository, times(1)).findByUserIdAndIsDeletedFalse(1L);
    }

    @Test
    public void testCreateTask() {
        // Given
        Task taskToSave = createTestTask("New Task", 1L);
        Task savedTask = createTestTask("New Task", 1L);
        savedTask.setId(1L);

        when(taskRepository.save(taskToSave)).thenReturn(savedTask);

        // When
        Task result = taskService.createTask(taskToSave);

        // Then
        assertEquals(1L, result.getId());
        assertEquals("New Task", result.getDescription());
        verify(taskRepository, times(1)).save(taskToSave);
    }

    @Test
    public void testDeleteTask() {
        // When
        taskService.deleteTask(1L);

        // Then
        verify(taskRepository, times(1)).markAsDeleted(1L);
    }

    private Task createTestTask(String description, Long userId) {
        Task task = new Task(description, LocalDate.now().plusDays(1), userId);
        task.setCreationDate(LocalDate.now());
        return task;
    }
}
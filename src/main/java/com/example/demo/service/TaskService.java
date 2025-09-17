package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    public Task createTask(Task task) {
        task.setCreationDate(LocalDate.now());

        // Validate due date
        if (task.getTargetDate() != null && task.getTargetDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Target date cannot be in the past");
        }

        Task savedTask = taskRepository.save(task);
        kafkaProducerService.sendMessage("taskEvents", "Task created: " + savedTask.getId());
        return savedTask;
    }

    @Cacheable(value = "tasksCache", key = "'allTasks'")
    public List<Task> getAllTasks() {
        return taskRepository.findByIsDeletedFalse();
    }

    @Cacheable(value = "tasksCache", key = "'pendingTasks_' + #userId")
    public List<Task> getPendingTasksByUserId(Long userId) {
        return taskRepository.findByUserIdAndIsDeletedFalse(userId);
    }

    @Transactional
    @CacheEvict(value = "tasksCache", key = "'task_' + #id")
    public void deleteTask(Long id) {
        taskRepository.markAsDeleted(id);
    }

    public List<Task> getOverdueTasksByUserId(Long userId) {
        List<Task> userTasks = taskRepository.findByUserIdAndIsDeletedFalse(userId);
        return userTasks.stream()
                .filter(Task::isOverdue)
                .toList();
    }
}
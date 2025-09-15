package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAllTasks() {
        return taskRepository.findByIsDeletedFalse();
    }

    public List<Task> getPendingTasksByUserId(Long userId) {
        return taskRepository.findByUserIdAndIsDeletedFalse(userId);
    }

    public Task createTask(Task task) {
        task.setCreationDate(LocalDate.now());
        return taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Long id) {
        taskRepository.markAsDeleted(id);
    }
}
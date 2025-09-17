package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.service.KafkaProducerService;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    public Task createTask(Task task) {
        task.setCreationDate(LocalDate.now());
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


    /*@CachePut(value = "tasksCache", key = "'task_' + #result.id")
    public Task createTask(Task task) {
        task.setCreationDate(LocalDate.now());
        return taskRepository.save(task);
    }*/

    @Transactional
    @CacheEvict(value = "tasksCache", key = "'task_' + #id")
    public void deleteTask(Long id) {
        taskRepository.markAsDeleted(id);
    }
}

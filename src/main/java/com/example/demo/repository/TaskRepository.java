package com.example.demo.repository;

import com.example.demo.model.Task;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.time.LocalDate;

@Repository
public class TaskRepository {
    private Map<Long, Task> tasks = new HashMap<>();
    private Long nextId = 1L;

    public List<Task> findAll() {
        return tasks.values().stream()
                .filter(task -> !task.isDeleted())
                .toList();
    }

    public List<Task> findPendingByUserId(Long userId) {
        return tasks.values().stream()
                .filter(task -> !task.isDeleted() && task.getUserId().equals(userId))
                .toList();
    }

    public Task save(Task task) {
        task.setId(nextId++);
        task.setCreationDate(LocalDate.now());
        tasks.put(task.getId(), task);
        return task;
    }

    public void markAsDeleted(Long id) {
        tasks.computeIfPresent(id, (key, task) -> {
            task.setDeleted(true);
            return task;
        });
    }
}

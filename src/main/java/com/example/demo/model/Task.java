package com.example.demo.model;

import java.time.LocalDate;

public class Task {
    private Long id;
    private String description;
    private LocalDate creationDate;
    private LocalDate targetDate;
    private Long userId;
    private boolean isDeleted;

    public Task() {}

    public Task(String description, LocalDate targetDate, Long userId) {
        this.description = description;
        this.targetDate = targetDate;
        this.userId = userId;
        this.isDeleted = false;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }
    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public boolean isDeleted() { return isDeleted; }
    public void setDeleted(boolean deleted) { isDeleted = deleted; }
}

package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(name = "creation_date", nullable = false)
    private LocalDate creationDate;

    @Column(name = "target_date")
    private LocalDate targetDate;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "is_deleted", nullable = false)
    private boolean isDeleted = false;

    @Column(name = "is_overdue", nullable = false)
    private boolean isOverdue = false;

    public Task() {}

    public Task(String description, LocalDate targetDate, Long userId) {
        this.description = description;
        this.targetDate = targetDate;
        this.userId = userId;
        this.creationDate = LocalDate.now();
        this.isDeleted = false;
        this.isOverdue = false;
    }

    // Getters and setters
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
    public boolean isOverdue() { return isOverdue; }
    public void setOverdue(boolean overdue) { isOverdue = overdue; }

    public boolean checkIfOverdue() {
        return targetDate != null &&
                targetDate.isBefore(LocalDate.now()) &&
                !isOverdue &&
                !isDeleted;
    }

    public String getTitle() {
        if (description == null) return "";
        return description.length() > 50 ? description.substring(0, 47) + "..." : description;
    }
}
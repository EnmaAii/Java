package com.example.demo.repository;

import com.example.demo.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByIsDeletedFalse();

    List<Task> findByUserIdAndIsDeletedFalse(Long userId);

    @Query("SELECT t FROM Task t WHERE t.targetDate < :today AND t.isOverdue = false AND t.isDeleted = false")
    List<Task> findOverdueTasks(@Param("today") LocalDate today);

    @Modifying
    @Transactional
    @Query("UPDATE Task t SET t.isDeleted = true WHERE t.id = :id")
    void markAsDeleted(@Param("id") Long id);

    @Modifying
    @Transactional
    @Query("UPDATE Task t SET t.isOverdue = true WHERE t.id = :taskId")
    void markAsOverdue(@Param("taskId") Long taskId);
}
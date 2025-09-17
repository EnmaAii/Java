package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import com.example.demo.model.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskSchedulerService {

    private static final Logger logger = LoggerFactory.getLogger(TaskSchedulerService.class);

    private final TaskRepository taskRepository;
    private final KafkaProducerService kafkaProducerService;
    private final NotificationService notificationService;

    public TaskSchedulerService(TaskRepository taskRepository,
                                KafkaProducerService kafkaProducerService,
                                NotificationService notificationService) {
        this.taskRepository = taskRepository;
        this.kafkaProducerService = kafkaProducerService;
        this.notificationService = notificationService;
    }

    // Check for overdue tasks every day at 8 AM
    @Scheduled(cron = "0 0 8 * * ?")
    public void checkOverdueTasks() {
        logger.info("Starting overdue tasks check...");

        LocalDate today = LocalDate.now();
        List<Task> overdueTasks = taskRepository.findOverdueTasks(today);

        logger.info("Found {} overdue tasks", overdueTasks.size());

        for (Task task : overdueTasks) {
            processOverdueTaskAsync(task);
        }
    }

    @Async
    public void processOverdueTaskAsync(Task task) {
        try {
            logger.info("Processing overdue task: {}", task.getId());

            // Mark task as overdue in database
            taskRepository.markAsOverdue(task.getId());

            // Send Kafka notification
            kafkaProducerService.sendMessage("taskEvents",
                    "Task overdue: " + task.getId() + " - User: " + task.getUserId());

            // Create notification for user
            Notification notification = new Notification(
                    "Task \"" + task.getTitle() + "\" is overdue!",
                    task.getUserId()
            );
            notificationService.createNotification(notification);

            logger.info("Successfully processed overdue task: {}", task.getId());

        } catch (Exception e) {
            logger.error("Error processing overdue task {}: {}", task.getId(), e.getMessage());
        }
    }

    // Additional scheduled method for cleanup or other periodic tasks
    @Scheduled(fixedRate = 3600000) // Every hour
    public void performHourlyMaintenance() {
        logger.info("Performing hourly maintenance tasks...");
    }
}
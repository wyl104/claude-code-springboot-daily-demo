package com.example.claudedemo.task;

import java.time.Instant;

public class TaskResponse {

    private final Long id;
    private final String title;
    private final String description;
    private final boolean completed;
    private final String statusLabel;
    private final Instant createdAt;
    private final Priority priority;

    private TaskResponse(Long id, String title, String description, boolean completed, String statusLabel, Instant createdAt, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.statusLabel = statusLabel;
        this.createdAt = createdAt;
        this.priority = priority;
    }

    public static TaskResponse from(Task task) {
        return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.isCompleted(),
            TaskStatusLabels.labelFor(task.isCompleted()),
            task.getCreatedAt(),
            task.getPriority()
        );
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getStatusLabel() {
        return statusLabel;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Priority getPriority() {
        return priority;
    }
}

package com.example.claudedemo.task;

import java.time.Instant;

public class Task {

    private final Long id;
    private final String title;
    private final String description;
    private final boolean completed;
    private final Instant createdAt;
    private final Priority priority;

    public Task(Long id, String title, String description, boolean completed, Instant createdAt, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.createdAt = createdAt;
        this.priority = priority;
    }

    public Task complete() {
        return new Task(id, title, description, true, createdAt, priority);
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

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Priority getPriority() {
        return priority;
    }
}

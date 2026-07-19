package com.example.claudedemo.task;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id) {
        super("任务不存在：id=" + id);
    }
}

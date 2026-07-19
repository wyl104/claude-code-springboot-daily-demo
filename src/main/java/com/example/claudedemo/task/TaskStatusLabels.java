package com.example.claudedemo.task;

final class TaskStatusLabels {

    private static final String COMPLETED = "已完成";
    private static final String PENDING = "待处理";

    private TaskStatusLabels() {
    }

    static String labelFor(boolean completed) {
        return completed ? COMPLETED : PENDING;
    }
}

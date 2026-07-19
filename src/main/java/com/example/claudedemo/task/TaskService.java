package com.example.claudedemo.task;

import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final Clock clock;

    public TaskService(TaskRepository taskRepository) {
        this(taskRepository, Clock.systemUTC());
    }

    TaskService(TaskRepository taskRepository, Clock clock) {
        this.taskRepository = taskRepository;
        this.clock = clock;
    }

    public List<TaskResponse> list() {
        List<TaskResponse> responses = new ArrayList<TaskResponse>();
        for (Task task : taskRepository.findAll()) {
            responses.add(TaskResponse.from(task));
        }
        return responses;
    }

    public TaskResponse get(Long id) {
        return TaskResponse.from(findExisting(id));
    }

    public TaskResponse create(CreateTaskRequest request) {
        Priority priority = request.getPriority() != null ? request.getPriority() : Priority.MEDIUM;
        Task task = new Task(
            null,
            request.getTitle().trim(),
            normalizeDescription(request.getDescription()),
            false,
            Instant.now(clock),
            priority
        );
        return TaskResponse.from(taskRepository.save(task));
    }

    public TaskResponse complete(Long id) {
        Task completed = findExisting(id).complete();
        return TaskResponse.from(taskRepository.save(completed));
    }

    public void delete(Long id) {
        findExisting(id);
        taskRepository.deleteById(id);
    }

    private Task findExisting(Long id) {
        return taskRepository.findById(id)
            .orElseThrow(() -> new TaskNotFoundException(id));
    }

    private String normalizeDescription(String description) {
        if (description == null) {
            return "";
        }
        return description.trim();
    }
}

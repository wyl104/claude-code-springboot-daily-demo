package com.example.claudedemo.task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryTaskRepository implements TaskRepository {

    private final Map<Long, Task> tasks = new LinkedHashMap<Long, Task>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public synchronized List<Task> findAll() {
        List<Task> result = new ArrayList<Task>(tasks.values());
        Collections.sort(result, Comparator.comparing(Task::getId));
        return result;
    }

    @Override
    public synchronized Optional<Task> findById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public synchronized Task save(Task task) {
        Long id = task.getId() == null ? sequence.incrementAndGet() : task.getId();
        Task saved = new Task(id, task.getTitle(), task.getDescription(), task.isCompleted(), task.getCreatedAt(), task.getPriority());
        tasks.put(id, saved);
        return saved;
    }

    @Override
    public synchronized void deleteById(Long id) {
        tasks.remove(id);
    }
}

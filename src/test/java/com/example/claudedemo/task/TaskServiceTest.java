package com.example.claudedemo.task;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    private static final Instant NOW = Instant.parse("2026-07-07T00:00:00Z");

    @Mock
    private TaskRepository taskRepository;

    @Test
    void create_trimsInputAndSavesIncompleteTask() {
        TaskService service = new TaskService(taskRepository, Clock.fixed(NOW, ZoneOffset.UTC));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> {
            Task task = invocation.getArgument(0);
            return new Task(1L, task.getTitle(), task.getDescription(), task.isCompleted(), task.getCreatedAt(), task.getPriority());
        });

        TaskResponse response = service.create(new CreateTaskRequest("  Try Claude Code  ", "  Daily workflow  "));

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getTitle()).isEqualTo("Try Claude Code");
        assertThat(response.getDescription()).isEqualTo("Daily workflow");
        assertThat(response.isCompleted()).isFalse();
        assertThat(response.getStatusLabel()).isEqualTo("待处理");
        assertThat(response.getCreatedAt()).isEqualTo(NOW);
    }

    @Test
    void list_returnsResponsesInRepositoryOrder() {
        TaskService service = new TaskService(taskRepository, Clock.fixed(NOW, ZoneOffset.UTC));
        when(taskRepository.findAll()).thenReturn(Arrays.asList(
            new Task(1L, "One", "", false, NOW, Priority.MEDIUM),
            new Task(2L, "Two", "Second", true, NOW, Priority.HIGH)
        ));

        assertThat(service.list())
            .extracting(TaskResponse::getTitle)
            .containsExactly("One", "Two");
    }

    @Test
    void complete_marksTaskCompleteWithoutChangingOriginalFields() {
        TaskService service = new TaskService(taskRepository, Clock.fixed(NOW, ZoneOffset.UTC));
        when(taskRepository.findById(7L)).thenReturn(Optional.of(new Task(7L, "Review", "Check code", false, NOW, Priority.LOW)));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TaskResponse response = service.complete(7L);

        assertThat(response.isCompleted()).isTrue();
        assertThat(response.getStatusLabel()).isEqualTo("已完成");
        assertThat(response.getTitle()).isEqualTo("Review");
        ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepository).save(captor.capture());
        assertThat(captor.getValue().isCompleted()).isTrue();
    }

    @Test
    void get_missingTaskThrowsDomainException() {
        TaskService service = new TaskService(taskRepository, Clock.fixed(NOW, ZoneOffset.UTC));
        when(taskRepository.findById(404L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.get(404L))
            .isInstanceOf(TaskNotFoundException.class)
            .hasMessageContaining("404");
    }

    @Test
    void create_withNullPriority_defaultsToMedium() {
        TaskService service = new TaskService(taskRepository, Clock.fixed(NOW, ZoneOffset.UTC));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> {
            Task task = invocation.getArgument(0);
            return new Task(1L, task.getTitle(), task.getDescription(), task.isCompleted(), task.getCreatedAt(), task.getPriority());
        });

        CreateTaskRequest request = new CreateTaskRequest("Buy milk", "Get it done");
        request.setPriority(null);
        TaskResponse response = service.create(request);

        assertThat(response.getPriority()).isEqualTo(Priority.MEDIUM);
    }

    @Test
    void create_withExplicitPriority_usesIt() {
        TaskService service = new TaskService(taskRepository, Clock.fixed(NOW, ZoneOffset.UTC));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> {
            Task task = invocation.getArgument(0);
            return new Task(2L, task.getTitle(), task.getDescription(), task.isCompleted(), task.getCreatedAt(), task.getPriority());
        });

        CreateTaskRequest request = new CreateTaskRequest("Urgent fix", "P0 issue");
        request.setPriority(Priority.HIGH);
        TaskResponse response = service.create(request);

        assertThat(response.getPriority()).isEqualTo(Priority.HIGH);
    }
}

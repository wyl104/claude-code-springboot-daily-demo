package com.example.claudedemo.task;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Test
    void list_returnsApiEnvelope() throws Exception {
        when(taskService.list()).thenReturn(Collections.singletonList(taskResponse(1L, "Try Claude Code", false)));

        mockMvc.perform(get("/api/tasks"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data[0].title").value("Try Claude Code"))
            .andExpect(jsonPath("$.data[0].statusLabel").value("待处理"));
    }

    @Test
    void create_validRequestReturnsCreatedTask() throws Exception {
        when(taskService.create(any(CreateTaskRequest.class))).thenReturn(taskResponse(10L, "New task", false));

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"New task\",\"description\":\"Use Claude\"}"))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", "/api/tasks/10"))
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.id").value(10));
    }

    @Test
    void create_blankTitleReturnsValidationError() throws Exception {
        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"\",\"description\":\"bad\"}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.success").value(false))
            .andExpect(jsonPath("$.error.code").value("VALIDATION_FAILED"))
            .andExpect(jsonPath("$.error.message", containsString("title")));
    }

    @Test
    void get_missingTaskReturns404Envelope() throws Exception {
        when(taskService.get(99L)).thenThrow(new TaskNotFoundException(99L));

        mockMvc.perform(get("/api/tasks/99"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.success").value(false))
            .andExpect(jsonPath("$.error.code").value("TASK_NOT_FOUND"));
    }

    @Test
    void complete_returnsCompletedTask() throws Exception {
        when(taskService.complete(2L)).thenReturn(taskResponse(2L, "Done", true));

        mockMvc.perform(patch("/api/tasks/2/complete"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.completed").value(true))
            .andExpect(jsonPath("$.data.statusLabel").value("已完成"));
    }

    @Test
    void delete_existingTaskReturnsOkEnvelope() throws Exception {
        doNothing().when(taskService).delete(3L);

        mockMvc.perform(delete("/api/tasks/3"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    void create_withPriorityField_returnsIt() throws Exception {
        when(taskService.create(any(CreateTaskRequest.class))).thenReturn(taskResponse(11L, "Urgent", false, Priority.HIGH));

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Urgent\",\"description\":\"P0 bug\",\"priority\":\"HIGH\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.data.priority").value("HIGH"));
    }

    private TaskResponse taskResponse(Long id, String title, boolean completed) {
        return taskResponse(id, title, completed, Priority.MEDIUM);
    }

    private TaskResponse taskResponse(Long id, String title, boolean completed, Priority priority) {
        return TaskResponse.from(new Task(id, title, "", completed, Instant.parse("2026-07-07T00:00:00Z"), priority));
    }
}

package com.example.claudedemo.task;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TaskStatusLabelsTest {

    @Test
    void labelForCompletedTask_returnsCompletedLabel() {
        assertThat(TaskStatusLabels.labelFor(true)).isEqualTo("已完成");
    }

    @Test
    void labelForIncompleteTask_returnsPendingLabel() {
        assertThat(TaskStatusLabels.labelFor(false)).isEqualTo("待处理");
    }
}

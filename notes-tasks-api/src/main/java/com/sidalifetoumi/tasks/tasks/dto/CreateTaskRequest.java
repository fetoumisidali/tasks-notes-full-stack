package com.sidalifetoumi.tasks.tasks.dto;

import com.sidalifetoumi.tasks.tasks.enums.TaskPriority;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/
public record CreateTaskRequest (
        String title,
        TaskPriority priority,
        Long projectId
) {
}

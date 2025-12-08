package com.sidalifetoumi.tasks.projects.dto;

import jakarta.validation.constraints.NotBlank;

/*
    @Author Fetoumi Sidali
    @Created 12/7/2025
*/
public record CreateProjectRequest (
        @NotBlank(message = "Project title is required")
        String title
) {
}

package com.sidalifetoumi.tasks.projects.dto;

/*
    @Author Fetoumi Sidali
    @Created 12/7/2025
*/

import lombok.Builder;

@Builder
public record ProjectResponse (
        Long id,
        String title
) {
}

package com.sidalifetoumi.tasks.tasks.dto;

import lombok.Builder;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/
@Builder
public record TaskResponse (
        Long id,
        String title,
        String status,
        String priority
) {
}

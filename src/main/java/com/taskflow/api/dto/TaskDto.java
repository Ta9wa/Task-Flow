package com.taskflow.api.dto;

public record TaskDto(
        Long id,
        String title,
        String description,
        boolean completed
) {}

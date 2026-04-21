package com.guilhermedilio.tasklist.dto;

import com.guilhermedilio.tasklist.entity.enums.StatusTask;

import java.time.OffsetDateTime;

public record DefaultTaskResponseDTO(
        Long id,
        String name,
        String description,
        StatusTask status,
        String details,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {
}

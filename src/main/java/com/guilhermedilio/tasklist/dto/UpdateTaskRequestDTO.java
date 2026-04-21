package com.guilhermedilio.tasklist.dto;

import jakarta.validation.constraints.Size;

public record UpdateTaskRequestDTO(

        @Size(max = 75, message = "O nome não pode passar de 75 caracteres")
        String name,

        String description,

        String details
) {
}
package com.guilhermedilio.tasklist.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequestDTO(
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 75, message = "O nome da tarefa não pode passar de 75 caracteres")
        String name,

        @NotBlank(message = "A descrição é obrigatória")
        String description,

        @NotBlank(message = "Os detalhes/observações são obrigatórios")
        String details
) {
}

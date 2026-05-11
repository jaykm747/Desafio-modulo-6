package com.example.todo_api.dto.request;

import jakarta.validation.constraints.NotBlank;

public record TaskRequest(
        @NotBlank(message = "Título obrigatório")
        String titulo,

        @NotBlank(message = "Descrição obrigatória")
        String descricao
) {}
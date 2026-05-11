package com.example.todo_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Username obrigatório")
        String username,

        @NotBlank(message = "Senha obrigatória")
        @Size(min = 6, message = "Senha mínimo 6 caracteres")
        String password
) {}
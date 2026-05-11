package com.example.todo_api.dto.response;

import com.example.todo_api.enums.TaskStatus;

public record TaskResponse(
        Long id,
        String titulo,
        String descricao,
        TaskStatus status,
        Long userId
) {}
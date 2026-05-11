package com.example.todo_api.dto.request;

import com.example.todo_api.enums.TaskStatus;

public record TaskUpdateRequest(
        String descricao,
        TaskStatus status
) {}
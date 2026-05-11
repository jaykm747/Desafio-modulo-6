package com.example.todo_api.controller;

import com.example.todo_api.dto.request.TaskRequest;
import com.example.todo_api.dto.request.TaskUpdateRequest;
import com.example.todo_api.dto.response.TaskResponse;
import com.example.todo_api.entity.User;
import com.example.todo_api.enums.TaskStatus;
import com.example.todo_api.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    private User currentUser() {
        return (User) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
    }

    @GetMapping
    public List<TaskResponse> getAll(
            @RequestParam(required = false) TaskStatus status) {
        return taskService.getAll(currentUser(), status);
    }

    @GetMapping("/{id}")
    public TaskResponse getById(@PathVariable Long id) {
        return taskService.getById(currentUser(), id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@Valid @RequestBody TaskRequest req) {
        return taskService.create(currentUser(), req);
    }

    @PatchMapping("/{id}")
    public TaskResponse update(@PathVariable Long id,
                               @RequestBody TaskUpdateRequest req) {
        return taskService.update(currentUser(), id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        taskService.delete(currentUser(), id);
    }
}

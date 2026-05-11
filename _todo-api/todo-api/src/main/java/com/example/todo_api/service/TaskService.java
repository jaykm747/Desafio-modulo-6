package com.example.todo_api.service;

import com.example.todo_api.dto.request.TaskRequest;
import com.example.todo_api.dto.request.TaskUpdateRequest;
import com.example.todo_api.dto.response.TaskResponse;
import com.example.todo_api.entity.Task;
import com.example.todo_api.entity.User;
import com.example.todo_api.enums.TaskStatus;
import com.example.todo_api.exception.ResourceNotFoundException;
import com.example.todo_api.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<TaskResponse> getAll(User user, TaskStatus status) {
        List<Task> tasks = (status != null)
                ? taskRepository.findByUserIdAndStatus(user.getId(), status)
                : taskRepository.findByUserId(user.getId());
        return tasks.stream().map(this::toResponse).toList();
    }

    public TaskResponse getById(User user, Long id) {
        Task task = taskRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada"));
        return toResponse(task);
    }

    public TaskResponse create(User user, TaskRequest req) {
        Task task = Task.builder()
                .titulo(req.titulo())
                .descricao(req.descricao())
                .status(TaskStatus.PENDENTE)
                .user(user)
                .build();
        return toResponse(taskRepository.save(task));
    }

    public TaskResponse update(User user, Long id, TaskUpdateRequest req) {
        Task task = taskRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada"));

        if (req.descricao() != null) task.setDescricao(req.descricao());
        if (req.status() != null) task.setStatus(req.status());

        return toResponse(taskRepository.save(task));
    }

    public void delete(User user, Long id) {
        Task task = taskRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada"));
        taskRepository.delete(task);
    }

    private TaskResponse toResponse(Task t) {
        return new TaskResponse(
                t.getId(),
                t.getTitulo(),
                t.getDescricao(),
                t.getStatus(),
                t.getUser().getId()
        );
    }
}

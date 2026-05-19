package com.New.Task.Task.Management.System.controller;

import com.New.Task.Task.Management.System.dto.TaskRequest;
import com.New.Task.Task.Management.System.dto.TaskResponse;
import com.New.Task.Task.Management.System.model.Task;
import com.New.Task.Task.Management.System.model.User;
import com.New.Task.Task.Management.System.service.TaskService;
import com.New.Task.Task.Management.System.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    @Autowired
    public TaskController(TaskService taskService, UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        if (request.getPriority() != null) task.setPriority(com.New.Task.Task.Management.System.model.Priority.valueOf(request.getPriority()));
        if (request.getStatus() != null) task.setStatus(com.New.Task.Task.Management.System.model.Status.valueOf(request.getStatus()));
        if (request.getAssigneeId() != null) {
            User u = userService.findById(request.getAssigneeId());
            task.setAssignee(u);
        }
        Task created = taskService.createTask(task);
        return ResponseEntity.status(201).body(toDto(created));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAll() {
        List<TaskResponse> list = taskService.getAllTasks().stream().map(this::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<TaskResponse>> getByAssignee(@PathVariable Long assigneeId) {
        List<TaskResponse> list = taskService.getTasksByAssignee(assigneeId).stream().map(this::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
        Task updated = new Task();
        updated.setTitle(request.getTitle());
        updated.setDescription(request.getDescription());
        updated.setDueDate(request.getDueDate());
        if (request.getPriority() != null) updated.setPriority(com.New.Task.Task.Management.System.model.Priority.valueOf(request.getPriority()));
        if (request.getStatus() != null) updated.setStatus(com.New.Task.Task.Management.System.model.Status.valueOf(request.getStatus()));
        Task result = taskService.updateTask(id, updated);
        return ResponseEntity.ok(toDto(result));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/assign/{userId}")
    public ResponseEntity<TaskResponse> assignTask(@PathVariable Long id, @PathVariable Long userId) {
        Task result = taskService.assignTask(id, userId);
        return ResponseEntity.ok(toDto(result));
    }

    @PostMapping("/{id}/status")
    public ResponseEntity<TaskResponse> changeStatus(@PathVariable Long id, @RequestParam String status) {
        Task result = taskService.changeStatus(id, status);
        return ResponseEntity.ok(toDto(result));
    }

    @PostMapping("/{id}/priority")
    public ResponseEntity<TaskResponse> changePriority(@PathVariable Long id, @RequestParam String priority) {
        Task result = taskService.changePriority(id, priority);
        return ResponseEntity.ok(toDto(result));
    }

    private TaskResponse toDto(Task t) {
        TaskResponse r = new TaskResponse();
        r.setId(t.getId());
        r.setTitle(t.getTitle());
        r.setDescription(t.getDescription());
        if (t.getAssignee() != null) {
            r.setAssigneeId(t.getAssignee().getId());
            r.setAssigneeUsername(t.getAssignee().getUsername());
        }
        r.setStatus(t.getStatus() != null ? t.getStatus().name() : null);
        r.setPriority(t.getPriority() != null ? t.getPriority().name() : null);
        r.setDueDate(t.getDueDate());
        r.setCreatedAt(t.getCreatedAt());
        r.setUpdatedAt(t.getUpdatedAt());
        return r;
    }
}

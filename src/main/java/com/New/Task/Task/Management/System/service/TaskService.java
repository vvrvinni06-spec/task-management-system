package com.New.Task.Task.Management.System.service;

import com.New.Task.Task.Management.System.model.Task;

import java.util.List;

public interface TaskService {
    Task createTask(Task task);
    Task updateTask(Long id, Task updated);
    void deleteTask(Long id);
    Task assignTask(Long taskId, Long userId);
    List<Task> getTasksByAssignee(Long assigneeId);
    List<Task> getAllTasks();
    Task changeStatus(Long taskId, String status);
    Task changePriority(Long taskId, String priority);
}

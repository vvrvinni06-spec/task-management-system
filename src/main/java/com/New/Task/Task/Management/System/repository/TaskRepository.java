package com.New.Task.Task.Management.System.repository;

import com.New.Task.Task.Management.System.model.Task;
import com.New.Task.Task.Management.System.model.Status;
import com.New.Task.Task.Management.System.model.Priority;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssigneeId(Long assigneeId);
    List<Task> findByStatus(Status status);
    List<Task> findByPriority(Priority priority);
}

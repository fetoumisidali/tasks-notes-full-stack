package com.sidalifetoumi.tasks.tasks;

import com.sidalifetoumi.tasks.tasks.dto.CreateTaskRequest;
import com.sidalifetoumi.tasks.tasks.dto.TaskResponse;
import com.sidalifetoumi.tasks.tasks.dto.UpdateTaskRequest;
import com.sidalifetoumi.tasks.tasks.enums.TaskStatus;

import java.util.List;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/
public interface TaskService {
    TaskResponse createTask(CreateTaskRequest createTaskRequest);
    List<TaskResponse> findAllTasks();
    TaskResponse findTaskById(Long id);
    List<TaskResponse> findTasksByProjectId(Long projectId);
    List<TaskResponse> findTasksByStatusAndProjectId(TaskStatus status,Long projectId);
    TaskResponse updateTask(UpdateTaskRequest updateTaskRequest);
    void deleteTaskById(Long id);
    TaskResponse updateTaskStatus(TaskStatus newStatus);
}

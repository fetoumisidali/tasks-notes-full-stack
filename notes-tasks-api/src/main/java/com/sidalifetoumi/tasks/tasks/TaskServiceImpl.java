package com.sidalifetoumi.tasks.tasks;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/

import com.sidalifetoumi.tasks.tasks.dto.CreateTaskRequest;
import com.sidalifetoumi.tasks.tasks.dto.TaskResponse;
import com.sidalifetoumi.tasks.tasks.dto.UpdateTaskRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public TaskServiceImpl(TaskRepository taskRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskResponse createTask(CreateTaskRequest createTaskRequest) {
        return null;
    }

    @Override
    public List<TaskResponse> findAllTasks() {
        return List.of();
    }

    @Override
    public TaskResponse findTaskById(Long id) {
        return null;
    }

    @Override
    public TaskResponse updateTask(UpdateTaskRequest updateTaskRequest) {
        return null;
    }

    @Override
    public void deleteTaskById(Long id) {

    }
}

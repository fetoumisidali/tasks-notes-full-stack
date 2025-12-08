package com.sidalifetoumi.tasks.tasks;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/

import com.sidalifetoumi.tasks.exceptions.ProjectNotFoundException;
import com.sidalifetoumi.tasks.exceptions.TaskNotFoundException;
import com.sidalifetoumi.tasks.projects.ProjectRepository;
import com.sidalifetoumi.tasks.tasks.dto.CreateTaskRequest;
import com.sidalifetoumi.tasks.tasks.dto.TaskResponse;
import com.sidalifetoumi.tasks.tasks.dto.UpdateTaskRequest;
import com.sidalifetoumi.tasks.tasks.enums.TaskStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final ProjectRepository projectRepository;

    public TaskServiceImpl(TaskRepository taskRepository, TaskMapper taskMapper, ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
        this.projectRepository = projectRepository;
    }

    @Override
    public TaskResponse createTask(CreateTaskRequest createTaskRequest) {
        var project = projectRepository.findById(createTaskRequest.projectId())
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        var task = taskMapper.toEntity(createTaskRequest);
        task.setProject(project);
        var savedTask = taskRepository.save(task);
        return taskMapper.toResponse(savedTask);
    }

    @Override
    public List<TaskResponse> findAllTasks() {

        return taskRepository.findAll().
                stream().map(taskMapper::toResponse)
                .toList();
    }

    @Override
    public TaskResponse findTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));
        return taskMapper.toResponse(task);
    }

    @Override
    public List<TaskResponse> findTasksByProjectId(Long projectId) {
        if(!projectRepository.existsById(projectId)){
            throw new ProjectNotFoundException("Project not found");
        }
        return taskRepository
                .findByProjectId(projectId)
                .stream().map(taskMapper::toResponse).toList();
    }

    @Override
    public List<TaskResponse> findTasksByStatusAndProjectId(TaskStatus status, Long projectId) {

        return taskRepository.findByStatusAndProjectId(status,projectId)
                .stream().map(taskMapper::toResponse).toList();
    }

    @Override
    public TaskResponse updateTask(UpdateTaskRequest updateTaskRequest) {
        return null;
    }

    @Override
    public void deleteTaskById(Long id) {
        if(!projectRepository.existsById(id)){
            throw new TaskNotFoundException("Task not found");
        }
        projectRepository.deleteById(id);
    }

    @Override
    public TaskResponse updateTaskStatus(TaskStatus newStatus) {
        return null;
    }
}

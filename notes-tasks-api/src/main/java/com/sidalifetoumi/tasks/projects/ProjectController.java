package com.sidalifetoumi.tasks.projects;

/*
    @Author Fetoumi Sidali
    @Created 12/7/2025
*/

import com.sidalifetoumi.tasks.projects.dto.CreateProjectRequest;
import com.sidalifetoumi.tasks.projects.dto.ProjectResponse;
import com.sidalifetoumi.tasks.projects.dto.UpdateProjectRequest;
import com.sidalifetoumi.tasks.tasks.TaskService;
import com.sidalifetoumi.tasks.tasks.dto.TaskResponse;
import com.sidalifetoumi.tasks.tasks.enums.TaskStatus;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final TaskService taskService;

    public ProjectController(ProjectService projectService, TaskService taskService) {
        this.projectService = projectService;
        this.taskService = taskService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectResponse createProject(@RequestBody @Valid CreateProjectRequest createProjectRequest){
        return projectService.createProject(createProjectRequest);
    }

    @GetMapping
    public List<ProjectResponse> findAllProjects(){
        return projectService.findAllProjects();
    }
    @GetMapping("/{id}")
    public ProjectResponse findProjectById(@PathVariable Long id){
        return projectService.findProjectById(id);
    }
    @GetMapping("/{id}/tasks")
    public List<TaskResponse> findAllProjectTasks(@PathVariable Long id){
       return taskService.findTasksByProjectId(id);
    }
    @GetMapping(value = "/{id}/tasks",params = "status")
    public List<TaskResponse> findAllProjectTasksByStatus(@RequestParam TaskStatus status,@PathVariable Long id ){
        return taskService.findTasksByStatusAndProjectId(status,id);
    }
    @PutMapping
    public TaskResponse updateProject(@RequestBody UpdateProjectRequest updateProjectRequest){
        return projectService.updateProject(updateProjectRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProjectById(@PathVariable Long id){
       projectService.deleteProjectById(id);
    }
}

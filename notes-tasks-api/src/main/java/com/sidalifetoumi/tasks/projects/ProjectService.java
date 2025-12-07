package com.sidalifetoumi.tasks.projects;

import com.sidalifetoumi.tasks.projects.dto.CreateProjectRequest;
import com.sidalifetoumi.tasks.projects.dto.ProjectResponse;
import com.sidalifetoumi.tasks.projects.dto.UpdateProjectRequest;
import com.sidalifetoumi.tasks.tasks.dto.CreateTaskRequest;
import com.sidalifetoumi.tasks.tasks.dto.TaskResponse;
import com.sidalifetoumi.tasks.tasks.dto.UpdateTaskRequest;

import java.util.List;/*
    @Author Fetoumi Sidali
    @Created 12/7/2025
*/
public interface ProjectService {
    ProjectResponse createProject(CreateProjectRequest createProjectRequest);
    List<ProjectResponse> findAllProjects();
    ProjectResponse findProjectById(Long id);
    TaskResponse updateProject(UpdateProjectRequest updateProjectRequest);
    void deleteProjectById(Long id);
}

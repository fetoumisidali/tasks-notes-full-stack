package com.sidalifetoumi.tasks.projects;

import com.sidalifetoumi.tasks.projects.dto.CreateProjectRequest;
import com.sidalifetoumi.tasks.projects.dto.ProjectResponse;
import org.springframework.stereotype.Component;

/*
    @Author Fetoumi Sidali
    @Created 12/7/2025
*/
@Component
public class ProjectMapper {

    public Project toEntity(CreateProjectRequest createProjectRequest){
        Project project = new Project();
        project.setTitle(createProjectRequest.title());
        return project;
    }

    public ProjectResponse toResponse(Project project){
        return ProjectResponse
                .builder().id(project.getId())
                .title(project.getTitle())
                .build();
    }
}

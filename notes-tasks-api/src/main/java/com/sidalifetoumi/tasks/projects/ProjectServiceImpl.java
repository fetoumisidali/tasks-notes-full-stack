package com.sidalifetoumi.tasks.projects;

/*
    @Author Fetoumi Sidali
    @Created 12/7/2025
*/

import com.sidalifetoumi.tasks.exceptions.ProjectNotFoundException;
import com.sidalifetoumi.tasks.projects.dto.CreateProjectRequest;
import com.sidalifetoumi.tasks.projects.dto.ProjectResponse;
import com.sidalifetoumi.tasks.projects.dto.UpdateProjectRequest;
import com.sidalifetoumi.tasks.tasks.dto.TaskResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService{

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    public ProjectServiceImpl(ProjectRepository projectRepository, ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.projectMapper = projectMapper;
    }

    @Override
    public ProjectResponse createProject(CreateProjectRequest createProjectRequest) {
        Project project = projectMapper.toEntity(createProjectRequest);
        var savedProject = projectRepository.save(project);
        return projectMapper.toResponse(savedProject);
    }

    @Override
    public List<ProjectResponse> findAllProjects() {
        return projectRepository.findAll().stream()
                .map(projectMapper::toResponse).toList();
    }

    @Override
    public ProjectResponse findProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        return projectMapper.toResponse(project);
    }

    @Override
    public TaskResponse updateProject(UpdateProjectRequest updateProjectRequest) {
        return null;
    }

    @Override
    public void deleteProjectById(Long id) {
        if(!projectRepository.existsById(id)){
            throw new ProjectNotFoundException("Project not found");
        }
        projectRepository.deleteById(id);
    }
}

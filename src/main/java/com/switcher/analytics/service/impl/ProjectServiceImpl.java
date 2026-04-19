package com.switcher.analytics.service.impl;

import com.switcher.analytics.dto.CreateProjectRequest;
import com.switcher.analytics.dto.ProjectResponse;
import com.switcher.analytics.model.Project;
import com.switcher.analytics.repository.ProjectRepository;
import com.switcher.analytics.service.ProjectService;
import com.switcher.analytics.util.ApiKeyGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    @Override
    public ProjectResponse createProject(String userId, CreateProjectRequest request) {

        Project project = Project.builder()
                .userId(userId)
                .name(request.getName())
                .apiKey(ApiKeyGenerator.generate())
                .createdAt(Instant.now())
                .build();

        Project saved = projectRepository.save(project);

        return map(saved);
    }

    @Override
    public List<ProjectResponse> getProjects(String userId) {
        return projectRepository.findByUserId(userId)
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public String regenerateApiKey(String userId, String projectId) {

        Project project = projectRepository.findByIdAndUserId(projectId, userId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        project.setApiKey(ApiKeyGenerator.generate());

        projectRepository.save(project);

        return project.getApiKey();
    }

    private ProjectResponse map(Project project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .name(project.getName())
                .apiKey(project.getApiKey())
                .build();
    }
}

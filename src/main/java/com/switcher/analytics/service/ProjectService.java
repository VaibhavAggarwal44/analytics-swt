package com.switcher.analytics.service;

import com.switcher.analytics.dto.CreateProjectRequest;
import com.switcher.analytics.dto.ProjectResponse;

import java.util.List;

public interface ProjectService {

    ProjectResponse createProject(String userId, CreateProjectRequest request);

    List<ProjectResponse> getProjects(String userId);

    String regenerateApiKey(String userId, String projectId);
}

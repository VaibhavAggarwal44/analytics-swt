package com.switcher.analytics.controller;

import com.switcher.analytics.dto.CreateProjectRequest;
import com.switcher.analytics.dto.ProjectResponse;
import com.switcher.analytics.dto.UserPrincipal;
import com.switcher.analytics.security.CurrentUser;
import com.switcher.analytics.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ProjectResponse createProject(@CurrentUser UserPrincipal user, @RequestBody CreateProjectRequest request) {
        return projectService.createProject(user.getUserId(), request);
    }

    @GetMapping
    public List<ProjectResponse> getProjects(@CurrentUser UserPrincipal user) {
        return projectService.getProjects(user.getUserId());
    }

    @PostMapping("/{id}/apikey/regenerate")
    public String regenerateApiKey(@CurrentUser UserPrincipal user, @PathVariable String id) {
        return projectService.regenerateApiKey(user.getUserId(), id);
    }

    @GetMapping("/me")
    public String me(@CurrentUser UserPrincipal user) {
        return user.getUserId();
    }
}

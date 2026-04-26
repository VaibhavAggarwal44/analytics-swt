package com.switcher.analytics.security;

import com.switcher.analytics.model.Project;
import com.switcher.analytics.repository.ProjectRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class ApiKeyAuthenticationFilter extends OncePerRequestFilter {

    private final ProjectRepository projectRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String apiKey = request.getHeader("X-API-KEY");

        if (request.getRequestURI().startsWith("/events")) {

            if (apiKey == null) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing API Key");
                return;
            }

            Project project = projectRepository.findByApiKey(apiKey)
                    .orElseThrow(() -> new RuntimeException("Invalid API Key"));
            request.setAttribute("projectId", project.getId());
        }

        filterChain.doFilter(request, response);
    }
}
package com.switcher.analytics.controller;

import com.switcher.analytics.dto.EventRequest;
import com.switcher.analytics.security.CurrentProject;
import com.switcher.analytics.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @PostMapping
    public void ingest(
            @CurrentProject String projectId,
            @RequestBody EventRequest request
    ) {
        eventService.ingest(projectId, request);
    }
}

package com.switcher.analytics.service.impl;

import com.switcher.analytics.dto.EventRequest;
import com.switcher.analytics.model.Event;
import com.switcher.analytics.repository.EventRepository;
import com.switcher.analytics.security.ProjectContext;
import com.switcher.analytics.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    @Override
    public void ingest(EventRequest request) {

        String projectId = ProjectContext.getProjectId();

        if (projectId == null) {
            throw new RuntimeException("Missing API Key");
        }

        Event event = Event.builder().projectId(projectId).eventType(request.getEventType()).timestamp(Instant.now()).payload(request.getPayload()).build();

        eventRepository.save(event);
    }
}

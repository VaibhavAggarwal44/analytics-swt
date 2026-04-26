package com.switcher.analytics.service.impl;

import com.switcher.analytics.dto.EventResponse;
import com.switcher.analytics.model.Event;
import com.switcher.analytics.model.Project;
import com.switcher.analytics.repository.EventRepository;
import com.switcher.analytics.repository.ProjectRepository;
import com.switcher.analytics.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalyticsServiceImpl implements AnalyticsService {

    private final EventRepository eventRepository;
    private final ProjectRepository projectRepository;

    @Override
    public Page<EventResponse> getEvents(String userId,
                                         String eventType,
                                         Instant startTime,
                                         Instant endTime,
                                         int page,
                                         int size) {

        // resolve user's projects (for now assume single or pick one later)
        List<Project> projects = projectRepository.findByUserId(userId);

        if (projects.isEmpty()) {
            return Page.empty();
        }

        String projectId = projects.get(0).getId(); // improve later

        Pageable pageable = PageRequest.of(page, size, Sort.by("timestamp").descending());

        Page<Event> events = eventRepository.search(
                projectId,
                eventType,
                startTime,
                endTime,
                pageable
        );

        return events.map(this::map);
    }

    private EventResponse map(Event event) {
        return EventResponse.builder()
                .id(event.getId())
                .eventType(event.getEventType())
                .timestamp(event.getTimestamp())
                .payload(event.getPayload())
                .build();
    }
}

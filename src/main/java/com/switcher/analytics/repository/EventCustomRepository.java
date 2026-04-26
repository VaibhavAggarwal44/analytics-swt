package com.switcher.analytics.repository;

import com.switcher.analytics.model.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.Instant;

public interface EventCustomRepository {
    Page<Event> search(String projectId,
                       String eventType,
                       Instant startTime,
                       Instant endTime,
                       Pageable pageable);
}

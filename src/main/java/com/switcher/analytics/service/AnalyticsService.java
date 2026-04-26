package com.switcher.analytics.service;

import com.switcher.analytics.dto.EventResponse;
import org.springframework.data.domain.Page;

import java.time.Instant;

public interface AnalyticsService {

    Page<EventResponse> getEvents(String userId,
                                  String eventType,
                                  Instant startTime,
                                  Instant endTime,
                                  int page,
                                  int size);
}

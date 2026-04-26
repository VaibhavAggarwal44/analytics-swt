package com.switcher.analytics.service;

import com.switcher.analytics.dto.EventRequest;

public interface EventService {
    void ingest(String projectId, EventRequest request);
}

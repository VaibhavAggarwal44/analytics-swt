package com.switcher.analytics.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.Map;

@Getter
@Builder
public class EventResponse {

    private String id;
    private String eventType;
    private Instant timestamp;
    private Map<String, Object> payload;
}

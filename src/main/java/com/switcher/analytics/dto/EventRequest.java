package com.switcher.analytics.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class EventRequest {

    private String eventType;

    private Map<String, Object> payload;
}

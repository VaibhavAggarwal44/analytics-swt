package com.switcher.analytics.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProjectResponse {

    private String id;
    private String name;
    private String apiKey;
}

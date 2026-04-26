package com.switcher.analytics.controller;

import com.switcher.analytics.dto.EventResponse;
import com.switcher.analytics.dto.UserPrincipal;
import com.switcher.analytics.security.CurrentUser;
import com.switcher.analytics.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/events")
    public Page<EventResponse> getEvents(
            @CurrentUser UserPrincipal user,
            @RequestParam(required = false) String eventType,
            @RequestParam(required = false) Instant startTime,
            @RequestParam(required = false) Instant endTime,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return analyticsService.getEvents(
                user.getUserId(),
                eventType,
                startTime,
                endTime,
                page,
                size
        );
    }
}

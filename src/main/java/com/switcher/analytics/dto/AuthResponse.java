package com.switcher.analytics.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AuthResponse {

    private String userId;
    private String email;
    private String token;
}

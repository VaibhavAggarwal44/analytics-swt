package com.switcher.analytics.service;

import com.switcher.analytics.dto.AuthResponse;
import com.switcher.analytics.dto.LoginRequest;
import com.switcher.analytics.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
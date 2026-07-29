package com.lifelineai.service;

import com.lifelineai.dto.auth.AuthResponse;
import com.lifelineai.dto.auth.LoginRequest;
import com.lifelineai.dto.auth.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refresh(String refreshToken);
}

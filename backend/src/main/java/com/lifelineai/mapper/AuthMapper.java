package com.lifelineai.mapper;

import java.util.Set;
import java.util.stream.Collectors;

import com.lifelineai.dto.auth.AuthResponse;
import com.lifelineai.model.entity.User;

public final class AuthMapper {

    private AuthMapper() {
    }

    public static AuthResponse toAuthResponse(User user, String accessToken, String refreshToken, long expiresIn) {
        AuthResponse response = new AuthResponse();
        response.setAccessToken(accessToken);
        response.setRefreshToken(refreshToken);
        response.setTokenType("Bearer");
        response.setExpiresIn(expiresIn);
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setRoles(toRoleNames(user));
        return response;
    }

    private static Set<String> toRoleNames(User user) {
        return user.getRoles().stream()
            .map(role -> role.getName())
            .collect(Collectors.toSet());
    }
}

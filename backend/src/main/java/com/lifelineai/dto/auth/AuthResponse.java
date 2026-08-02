package com.lifelineai.dto.auth;

import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "Authentication Response",
        description = "Response returned after successful user authentication or registration."
)
public class AuthResponse {

    @Schema(
            description = "JWT access token used for authenticating API requests",
            example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhbmFzQGV4YW1wbGUuY29tIn0.signature"
    )
    private String accessToken;

    @Schema(
            description = "JWT refresh token used to generate a new access token",
            example = "eyJhbGciOiJIUzI1NiJ9.refresh.token.signature"
    )
    private String refreshToken;

    @Schema(
            description = "Authentication token type",
            example = "Bearer"
    )
    private String tokenType;

    @Schema(
            description = "Access token validity period in seconds",
            example = "3600"
    )
    private Long expiresIn;

    @Schema(
            description = "Authenticated user's full name",
            example = "Shaik Anas"
    )
    private String fullName;

    @Schema(
            description = "Authenticated user's email address",
            example = "anas@example.com"
    )
    private String email;

    @Schema(
            description = "Roles assigned to the authenticated user",
            example = "[\"ROLE_USER\"]"
    )
    private Set<String> roles;

    public AuthResponse() {
    }

    public AuthResponse(
            String accessToken,
            String refreshToken,
            String tokenType,
            Long expiresIn,
            String fullName,
            String email,
            Set<String> roles) {

        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.tokenType = tokenType;
        this.expiresIn = expiresIn;
        this.fullName = fullName;
        this.email = email;
        this.roles = roles;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}
package com.lifelineai.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(
        name = "Refresh Token Request",
        description = "Request payload used to generate a new JWT access token using a valid refresh token."
)
public class RefreshTokenRequest {

    @Schema(
            description = "Valid JWT refresh token issued during login or registration",
            example = "eyJhbGciOiJIUzI1NiJ9.refresh.token.signature",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    private String refreshToken;

    public RefreshTokenRequest() {
    }

    public RefreshTokenRequest(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}
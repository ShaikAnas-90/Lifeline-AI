package com.lifelineai.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(
        name = "Register Request",
        description = "Request payload for registering a new user account."
)
public class RegisterRequest {

    @Schema(
            description = "Full name of the user",
            example = "Shaik Anas",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    @Size(max = 150)
    private String fullName;

    @Schema(
            description = "Email address of the user",
            example = "anas@example.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    @Email
    @Size(max = 255)
    private String email;

    @Schema(
            description = "Mobile phone number",
            example = "9876543210"
    )
    @Size(max = 30)
    private String phoneNumber;

    @Schema(
            description = "Password (minimum 8 characters)",
            example = "Password@123",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    @Size(min = 8, max = 100)
    private String password;

    public RegisterRequest() {
    }

    public RegisterRequest(
            String fullName,
            String email,
            String phoneNumber,
            String password) {

        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
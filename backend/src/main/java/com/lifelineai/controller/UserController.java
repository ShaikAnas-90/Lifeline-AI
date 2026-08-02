package com.lifelineai.controller;

import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.user.EmergencyContactRequest;
import com.lifelineai.dto.user.EmergencyContactResponse;
import com.lifelineai.dto.user.UserProfileResponse;
import com.lifelineai.dto.user.UserProfileUpdateRequest;
import com.lifelineai.service.CurrentUserService;
import com.lifelineai.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping({"/api/v1/users", "/api/user"})
@Tag(
        name = "Users",
        description = "APIs for managing user profiles, medical information, and emergency contacts."
)
public class UserController {

    private final UserService userService;
    private final CurrentUserService currentUserService;

    public UserController(
            UserService userService,
            CurrentUserService currentUserService) {

        this.userService = userService;
        this.currentUserService = currentUserService;
    }

    @Operation(
            summary = "Get User Profile",
            description = "Returns the profile information of the currently authenticated user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "User profile retrieved successfully",
                    content = @Content(schema = @Schema(implementation = UserProfileResponse.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @GetMapping("/profile")
    public ResponseEntity<UserProfileResponse> getProfile() {

        UUID userId = currentUserService.currentUserId();

        return ResponseEntity.ok(
                userService.getProfile(userId));
    }

    @Operation(
            summary = "Update User Profile",
            description = "Updates the personal profile details of the currently authenticated user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Profile updated successfully",
                    content = @Content(schema = @Schema(implementation = UserProfileResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid profile information"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @PutMapping("/profile")
    public ResponseEntity<UserProfileResponse> updateProfile(

            @Valid
            @RequestBody
            @Parameter(description = "Updated profile information", required = true)
            UserProfileUpdateRequest request) {

        UUID userId = currentUserService.currentUserId();

        return ResponseEntity.ok(
                userService.updateProfile(userId, request));
    }

    @Operation(
            summary = "Update Medical Information",
            description = "Updates the medical details of the currently authenticated user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Medical information updated successfully",
                    content = @Content(schema = @Schema(implementation = UserProfileResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid medical information"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @PutMapping("/medical")
    public ResponseEntity<UserProfileResponse> updateMedical(

            @Valid
            @RequestBody
            @Parameter(description = "Updated medical information", required = true)
            UserProfileUpdateRequest request) {

        UUID userId = currentUserService.currentUserId();

        return ResponseEntity.ok(
                userService.updateProfile(userId, request));
    }

    @Operation(
            summary = "Add Emergency Contact",
            description = "Adds a new emergency contact for the authenticated user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Emergency contact added successfully",
                    content = @Content(schema = @Schema(implementation = EmergencyContactResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid emergency contact information"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @PostMapping("/contacts")
    public ResponseEntity<EmergencyContactResponse> addEmergencyContact(

            @Valid
            @RequestBody
            @Parameter(description = "Emergency contact information", required = true)
            EmergencyContactRequest request) {

        UUID userId = currentUserService.currentUserId();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.addEmergencyContact(userId, request));
    }

    @Operation(
            summary = "Remove Emergency Contact",
            description = "Removes an emergency contact belonging to the authenticated user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Emergency contact removed successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Emergency contact not found"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })
    @DeleteMapping("/contacts/{contactId}")
    public ResponseEntity<Void> removeEmergencyContact(

            @Parameter(description = "Emergency Contact UUID", required = true)
            @PathVariable UUID contactId) {

        UUID userId = currentUserService.currentUserId();

        userService.removeEmergencyContact(userId, contactId);

        return ResponseEntity.noContent().build();
    }
}
package com.lifelineai.controller;

import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lifelineai.dto.user.EmergencyContactRequest;
import com.lifelineai.dto.user.EmergencyContactResponse;
import com.lifelineai.dto.user.UserProfileResponse;
import com.lifelineai.dto.user.UserProfileUpdateRequest;
import com.lifelineai.service.CurrentUserService;
import com.lifelineai.service.UserService;

@RestController
@RequestMapping({"/api/v1/users", "/api/user"})
public class UserController {

    private final UserService userService;
    private final CurrentUserService currentUserService;

    public UserController(UserService userService, CurrentUserService currentUserService) {
        this.userService = userService;
        this.currentUserService = currentUserService;
    }

    @GetMapping("/profile")
    public ResponseEntity<UserProfileResponse> getProfile() {
        UUID userId = currentUserService.currentUserId();
        return ResponseEntity.ok(userService.getProfile(userId));
    }

    @PutMapping("/profile")
    public ResponseEntity<UserProfileResponse> updateProfile(@Valid @RequestBody UserProfileUpdateRequest request) {
        UUID userId = currentUserService.currentUserId();
        return ResponseEntity.ok(userService.updateProfile(userId, request));
    }

    @PutMapping("/medical")
    public ResponseEntity<UserProfileResponse> updateMedical(@Valid @RequestBody UserProfileUpdateRequest request) {
        UUID userId = currentUserService.currentUserId();
        return ResponseEntity.ok(userService.updateProfile(userId, request));
    }

    @PostMapping("/contacts")
    public ResponseEntity<EmergencyContactResponse> addEmergencyContact(@Valid @RequestBody EmergencyContactRequest request) {
        UUID userId = currentUserService.currentUserId();
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.addEmergencyContact(userId, request));
    }

    @DeleteMapping("/contacts/{contactId}")
    public ResponseEntity<Void> removeEmergencyContact(@PathVariable UUID contactId) {
        UUID userId = currentUserService.currentUserId();
        userService.removeEmergencyContact(userId, contactId);
        return ResponseEntity.noContent().build();
    }
}

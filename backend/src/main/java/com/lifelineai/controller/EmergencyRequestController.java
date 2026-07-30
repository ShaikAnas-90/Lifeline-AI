package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.sos.EmergencyRequestRequest;
import com.lifelineai.dto.sos.EmergencyRequestResponse;
import com.lifelineai.exception.BusinessException;
import com.lifelineai.model.entity.User;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.EmergencyRequestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/sos")
@Validated
public class EmergencyRequestController {

    private final EmergencyRequestService emergencyRequestService;
    private final UserRepository userRepository;

    public EmergencyRequestController(
            EmergencyRequestService emergencyRequestService,
            UserRepository userRepository) {

        this.emergencyRequestService = emergencyRequestService;
        this.userRepository = userRepository;
    }

    private UUID getUserId(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User not found"));

        return user.getId();
    }

    @PostMapping
    public ResponseEntity<EmergencyRequestResponse> createEmergencyRequest(
            Authentication authentication,
            @Valid @RequestBody EmergencyRequestRequest request) {

        return ResponseEntity.ok(
                emergencyRequestService.createEmergencyRequest(
                        getUserId(authentication),
                        request));
    }

    @GetMapping
    public ResponseEntity<List<EmergencyRequestResponse>> getEmergencyRequests(
            Authentication authentication) {

        return ResponseEntity.ok(
                emergencyRequestService.getEmergencyRequests(
                        getUserId(authentication)));
    }

    @GetMapping("/{requestId}")
    public ResponseEntity<EmergencyRequestResponse> getEmergencyRequest(
            Authentication authentication,
            @PathVariable UUID requestId) {

        return ResponseEntity.ok(
                emergencyRequestService.getEmergencyRequest(
                        getUserId(authentication),
                        requestId));
    }

    @PatchMapping("/{requestId}/resolve")
    public ResponseEntity<EmergencyRequestResponse> resolveEmergencyRequest(
            Authentication authentication,
            @PathVariable UUID requestId) {

        return ResponseEntity.ok(
                emergencyRequestService.resolveEmergencyRequest(
                        getUserId(authentication),
                        requestId));
    }
}
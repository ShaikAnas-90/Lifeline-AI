package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.ambulance.AmbulanceRequestRequest;
import com.lifelineai.dto.ambulance.AmbulanceRequestResponse;
import com.lifelineai.exception.BusinessException;
import com.lifelineai.model.entity.User;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.AmbulanceRequestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/ambulance")
@Validated
public class AmbulanceRequestController {

    private final AmbulanceRequestService ambulanceRequestService;
    private final UserRepository userRepository;

    public AmbulanceRequestController(
            AmbulanceRequestService ambulanceRequestService,
            UserRepository userRepository) {

        this.ambulanceRequestService = ambulanceRequestService;
        this.userRepository = userRepository;
    }

    private UUID getUserId(Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User not found"));

        return user.getId();
    }

    @PostMapping
    public ResponseEntity<AmbulanceRequestResponse> createAmbulanceRequest(
            Authentication authentication,
            @Valid @RequestBody AmbulanceRequestRequest request) {

        return ResponseEntity.ok(
                ambulanceRequestService.createAmbulanceRequest(
                        getUserId(authentication),
                        request));
    }

    @GetMapping
    public ResponseEntity<List<AmbulanceRequestResponse>> getAmbulanceRequests(
            Authentication authentication) {

        return ResponseEntity.ok(
                ambulanceRequestService.getAmbulanceRequests(
                        getUserId(authentication)));
    }

    @GetMapping("/{requestId}")
    public ResponseEntity<AmbulanceRequestResponse> getAmbulanceRequest(
            Authentication authentication,
            @PathVariable UUID requestId) {

        return ResponseEntity.ok(
                ambulanceRequestService.getAmbulanceRequest(
                        getUserId(authentication),
                        requestId));
    }

    @PatchMapping("/{requestId}/cancel")
    public ResponseEntity<AmbulanceRequestResponse> cancelAmbulanceRequest(
            Authentication authentication,
            @PathVariable UUID requestId) {

        return ResponseEntity.ok(
                ambulanceRequestService.cancelAmbulanceRequest(
                        getUserId(authentication),
                        requestId));
    }

    @PatchMapping("/{requestId}/complete")
    public ResponseEntity<AmbulanceRequestResponse> completeAmbulanceRequest(
            @PathVariable UUID requestId) {

        return ResponseEntity.ok(
                ambulanceRequestService.completeAmbulanceRequest(requestId));
    }
}
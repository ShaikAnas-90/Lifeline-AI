package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.dto.sos.EmergencyRequestRequest;
import com.lifelineai.dto.sos.EmergencyRequestResponse;

public interface EmergencyRequestService {

    EmergencyRequestResponse createEmergencyRequest(
            UUID userId,
            EmergencyRequestRequest request);

    List<EmergencyRequestResponse> getEmergencyRequests(UUID userId);

    EmergencyRequestResponse getEmergencyRequest(
            UUID userId,
            UUID requestId);

    EmergencyRequestResponse resolveEmergencyRequest(
            UUID userId,
            UUID requestId);
}
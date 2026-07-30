package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.dto.ambulance.AmbulanceRequestRequest;
import com.lifelineai.dto.ambulance.AmbulanceRequestResponse;

public interface AmbulanceRequestService {

    AmbulanceRequestResponse createAmbulanceRequest(
            UUID userId,
            AmbulanceRequestRequest request);

    List<AmbulanceRequestResponse> getAmbulanceRequests(
            UUID userId);

    AmbulanceRequestResponse getAmbulanceRequest(
            UUID userId,
            UUID requestId);

    AmbulanceRequestResponse cancelAmbulanceRequest(
            UUID userId,
            UUID requestId);

    AmbulanceRequestResponse completeAmbulanceRequest(
            UUID requestId);
}
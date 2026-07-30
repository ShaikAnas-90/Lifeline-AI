package com.lifelineai.service.impl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.lifelineai.dto.ambulance.AmbulanceRequestRequest;
import com.lifelineai.dto.ambulance.AmbulanceRequestResponse;
import com.lifelineai.exception.BusinessException;
import com.lifelineai.mapper.AmbulanceRequestMapper;
import com.lifelineai.model.entity.AmbulanceRequest;
import com.lifelineai.model.entity.EmergencyRequest;
import com.lifelineai.model.entity.Hospital;
import com.lifelineai.model.entity.User;
import com.lifelineai.model.enums.AmbulanceStatus;
import com.lifelineai.repository.AmbulanceRequestRepository;
import com.lifelineai.repository.EmergencyRequestRepository;
import com.lifelineai.repository.HospitalRepository;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.AmbulanceRequestService;

@Service
public class AmbulanceRequestServiceImpl implements AmbulanceRequestService {

    private final AmbulanceRequestRepository ambulanceRequestRepository;
    private final UserRepository userRepository;
    private final HospitalRepository hospitalRepository;
    private final EmergencyRequestRepository emergencyRequestRepository;

    public AmbulanceRequestServiceImpl(
            AmbulanceRequestRepository ambulanceRequestRepository,
            UserRepository userRepository,
            HospitalRepository hospitalRepository,
            EmergencyRequestRepository emergencyRequestRepository) {

        this.ambulanceRequestRepository = ambulanceRequestRepository;
        this.userRepository = userRepository;
        this.hospitalRepository = hospitalRepository;
        this.emergencyRequestRepository = emergencyRequestRepository;
    }

    @Override
    public AmbulanceRequestResponse createAmbulanceRequest(
            UUID userId,
            AmbulanceRequestRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        Hospital hospital = hospitalRepository.findById(request.getHospitalId())
                .orElseThrow(() -> new BusinessException("Hospital not found"));

        EmergencyRequest emergencyRequest =
                emergencyRequestRepository.findByIdAndUserId(
                        request.getEmergencyRequestId(),
                        userId)
                .orElseThrow(() -> new BusinessException("Emergency request not found"));

        AmbulanceRequest ambulanceRequest =
                AmbulanceRequestMapper.toEntity(
                        request,
                        user,
                        hospital,
                        emergencyRequest);

        ambulanceRequest =
                ambulanceRequestRepository.save(ambulanceRequest);

        return AmbulanceRequestMapper.toResponse(ambulanceRequest);
    }

    @Override
    public List<AmbulanceRequestResponse> getAmbulanceRequests(UUID userId) {

        return ambulanceRequestRepository
                .findAllByUserIdOrderByRequestedAtDesc(userId)
                .stream()
                .map(AmbulanceRequestMapper::toResponse)
                .toList();
    }

    @Override
    public AmbulanceRequestResponse getAmbulanceRequest(
            UUID userId,
            UUID requestId) {

        AmbulanceRequest ambulanceRequest =
                ambulanceRequestRepository
                        .findByIdAndUserId(requestId, userId)
                        .orElseThrow(() ->
                                new BusinessException("Ambulance request not found"));

        return AmbulanceRequestMapper.toResponse(ambulanceRequest);
    }

    @Override
    public AmbulanceRequestResponse cancelAmbulanceRequest(
            UUID userId,
            UUID requestId) {

        AmbulanceRequest ambulanceRequest =
                ambulanceRequestRepository
                        .findByIdAndUserId(requestId, userId)
                        .orElseThrow(() ->
                                new BusinessException("Ambulance request not found"));

        ambulanceRequest.setStatus(AmbulanceStatus.CANCELLED);

        ambulanceRequest =
                ambulanceRequestRepository.save(ambulanceRequest);

        return AmbulanceRequestMapper.toResponse(ambulanceRequest);
    }

    @Override
    public AmbulanceRequestResponse completeAmbulanceRequest(
            UUID requestId) {

        AmbulanceRequest ambulanceRequest =
                ambulanceRequestRepository.findById(requestId)
                        .orElseThrow(() ->
                                new BusinessException("Ambulance request not found"));

        ambulanceRequest.setStatus(AmbulanceStatus.COMPLETED);
        ambulanceRequest.setCompletedAt(OffsetDateTime.now());

        ambulanceRequest =
                ambulanceRequestRepository.save(ambulanceRequest);

        return AmbulanceRequestMapper.toResponse(ambulanceRequest);
    }
}
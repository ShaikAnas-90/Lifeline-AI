package com.lifelineai.service.impl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lifelineai.dto.sos.EmergencyRequestRequest;
import com.lifelineai.dto.sos.EmergencyRequestResponse;
import com.lifelineai.exception.BusinessException;
import com.lifelineai.mapper.EmergencyRequestMapper;
import com.lifelineai.model.entity.EmergencyRequest;
import com.lifelineai.model.entity.EmergencyStatus;
import com.lifelineai.model.entity.User;
import com.lifelineai.repository.EmergencyRequestRepository;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.EmergencyRequestService;

@Service
@Transactional
public class EmergencyRequestServiceImpl implements EmergencyRequestService {

    private final EmergencyRequestRepository emergencyRequestRepository;
    private final UserRepository userRepository;

    public EmergencyRequestServiceImpl(
            EmergencyRequestRepository emergencyRequestRepository,
            UserRepository userRepository) {

        this.emergencyRequestRepository = emergencyRequestRepository;
        this.userRepository = userRepository;
    }

    @Override
    public EmergencyRequestResponse createEmergencyRequest(
            UUID userId,
            EmergencyRequestRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        EmergencyRequest emergencyRequest =
                EmergencyRequestMapper.toEntity(request);

        emergencyRequest.setUser(user);

        EmergencyRequest saved =
                emergencyRequestRepository.save(emergencyRequest);

        return EmergencyRequestMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmergencyRequestResponse> getEmergencyRequests(UUID userId) {

        userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        return emergencyRequestRepository
                .findAllByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(EmergencyRequestMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public EmergencyRequestResponse getEmergencyRequest(
            UUID userId,
            UUID requestId) {

        EmergencyRequest request =
                emergencyRequestRepository
                        .findByIdAndUserId(requestId, userId)
                        .orElseThrow(() ->
                                new BusinessException("Emergency request not found"));

        return EmergencyRequestMapper.toResponse(request);
    }

    @Override
    public EmergencyRequestResponse resolveEmergencyRequest(
            UUID userId,
            UUID requestId) {

        EmergencyRequest request =
                emergencyRequestRepository
                        .findByIdAndUserId(requestId, userId)
                        .orElseThrow(() ->
                                new BusinessException("Emergency request not found"));

        request.setStatus(EmergencyStatus.RESOLVED);
        request.setResolvedAt(OffsetDateTime.now());

        EmergencyRequest saved =
                emergencyRequestRepository.save(request);

        return EmergencyRequestMapper.toResponse(saved);
    }
}
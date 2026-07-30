package com.lifelineai.mapper;

import java.time.OffsetDateTime;

import com.lifelineai.dto.sos.EmergencyRequestRequest;
import com.lifelineai.dto.sos.EmergencyRequestResponse;
import com.lifelineai.model.entity.EmergencyRequest;
import com.lifelineai.model.entity.EmergencyStatus;

public final class EmergencyRequestMapper {

    private EmergencyRequestMapper() {
    }

    public static EmergencyRequest toEntity(EmergencyRequestRequest request) {

        EmergencyRequest entity = new EmergencyRequest();

        entity.setEmergencyType(request.getEmergencyType());
        entity.setLatitude(request.getLatitude());
        entity.setLongitude(request.getLongitude());
        entity.setAddress(request.getAddress());
        entity.setStatus(EmergencyStatus.ACTIVE);
        entity.setCreatedAt(OffsetDateTime.now());

        return entity;
    }

    public static EmergencyRequestResponse toResponse(EmergencyRequest entity) {

        EmergencyRequestResponse response = new EmergencyRequestResponse();

        response.setId(entity.getId());
        response.setEmergencyType(entity.getEmergencyType());
        response.setLatitude(entity.getLatitude());
        response.setLongitude(entity.getLongitude());
        response.setAddress(entity.getAddress());
        response.setStatus(entity.getStatus());
        response.setCreatedAt(entity.getCreatedAt());
        response.setResolvedAt(entity.getResolvedAt());

        return response;
    }
}
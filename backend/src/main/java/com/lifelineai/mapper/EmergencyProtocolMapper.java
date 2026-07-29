package com.lifelineai.mapper;

import com.lifelineai.dto.protocol.EmergencyProtocolResponse;
import com.lifelineai.model.entity.EmergencyProtocol;

public final class EmergencyProtocolMapper {

    private EmergencyProtocolMapper() {
    }

    public static EmergencyProtocolResponse toResponse(EmergencyProtocol protocol) {
        EmergencyProtocolResponse response = new EmergencyProtocolResponse();
        response.setId(protocol.getId());
        response.setCode(protocol.getCode());
        response.setTitle(protocol.getTitle());
        response.setProtocolVersion(protocol.getProtocolVersion());
        response.setSeverityRank(protocol.getSeverityRank());
        response.setTriageSummary(protocol.getTriageSummary());
        response.setResponseInstructions(protocol.getResponseInstructions());
        response.setDoctorRecommendationThreshold(protocol.getDoctorRecommendationThreshold());
        response.setVerified(protocol.getVerified());
        return response;
    }
}

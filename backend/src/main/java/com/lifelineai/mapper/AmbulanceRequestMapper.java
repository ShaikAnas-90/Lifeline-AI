package com.lifelineai.mapper;

import com.lifelineai.dto.ambulance.AmbulanceRequestRequest;
import com.lifelineai.dto.ambulance.AmbulanceRequestResponse;
import com.lifelineai.model.entity.AmbulanceRequest;
import com.lifelineai.model.entity.EmergencyRequest;
import com.lifelineai.model.entity.Hospital;
import com.lifelineai.model.entity.User;
import com.lifelineai.model.enums.AmbulanceStatus;

public final class AmbulanceRequestMapper {

    private AmbulanceRequestMapper() {
    }

    public static AmbulanceRequest toEntity(
            AmbulanceRequestRequest request,
            User user,
            Hospital hospital,
            EmergencyRequest emergencyRequest) {

        AmbulanceRequest ambulanceRequest = new AmbulanceRequest();

        ambulanceRequest.setUser(user);
        ambulanceRequest.setHospital(hospital);
        ambulanceRequest.setEmergencyRequest(emergencyRequest);

        ambulanceRequest.setPickupLatitude(request.getPickupLatitude());
        ambulanceRequest.setPickupLongitude(request.getPickupLongitude());
        ambulanceRequest.setPickupAddress(request.getPickupAddress());

        ambulanceRequest.setStatus(AmbulanceStatus.REQUESTED);

        return ambulanceRequest;
    }

    public static AmbulanceRequestResponse toResponse(
            AmbulanceRequest ambulanceRequest) {

        AmbulanceRequestResponse response = new AmbulanceRequestResponse();

        response.setId(ambulanceRequest.getId());
        response.setUserId(ambulanceRequest.getUser().getId());
        response.setHospitalId(ambulanceRequest.getHospital().getId());
        response.setEmergencyRequestId(
                ambulanceRequest.getEmergencyRequest().getId());

        response.setPickupLatitude(
                ambulanceRequest.getPickupLatitude());
        response.setPickupLongitude(
                ambulanceRequest.getPickupLongitude());
        response.setPickupAddress(
                ambulanceRequest.getPickupAddress());

        response.setStatus(ambulanceRequest.getStatus());

        response.setRequestedAt(
                ambulanceRequest.getRequestedAt());
        response.setCompletedAt(
                ambulanceRequest.getCompletedAt());

        return response;
    }
}
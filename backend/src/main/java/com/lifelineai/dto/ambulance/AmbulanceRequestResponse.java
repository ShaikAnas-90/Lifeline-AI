package com.lifelineai.dto.ambulance;

import java.time.OffsetDateTime;
import java.util.UUID;

import com.lifelineai.model.enums.AmbulanceStatus;

public class AmbulanceRequestResponse {

    private UUID id;
    private UUID userId;
    private UUID hospitalId;
    private UUID emergencyRequestId;

    private Double pickupLatitude;
    private Double pickupLongitude;
    private String pickupAddress;

    private AmbulanceStatus status;

    private OffsetDateTime requestedAt;
    private OffsetDateTime completedAt;

    public AmbulanceRequestResponse() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public UUID getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(UUID hospitalId) {
        this.hospitalId = hospitalId;
    }

    public UUID getEmergencyRequestId() {
        return emergencyRequestId;
    }

    public void setEmergencyRequestId(UUID emergencyRequestId) {
        this.emergencyRequestId = emergencyRequestId;
    }

    public Double getPickupLatitude() {
        return pickupLatitude;
    }

    public void setPickupLatitude(Double pickupLatitude) {
        this.pickupLatitude = pickupLatitude;
    }

    public Double getPickupLongitude() {
        return pickupLongitude;
    }

    public void setPickupLongitude(Double pickupLongitude) {
        this.pickupLongitude = pickupLongitude;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public AmbulanceStatus getStatus() {
        return status;
    }

    public void setStatus(AmbulanceStatus status) {
        this.status = status;
    }

    public OffsetDateTime getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(OffsetDateTime requestedAt) {
        this.requestedAt = requestedAt;
    }

    public OffsetDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(OffsetDateTime completedAt) {
        this.completedAt = completedAt;
    }
}
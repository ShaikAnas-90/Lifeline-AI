package com.lifelineai.mapper;

import com.lifelineai.dto.request.BloodBankRequest;
import com.lifelineai.dto.response.BloodBankResponse;
import com.lifelineai.model.entity.BloodBank;

public final class BloodBankMapper {

    private BloodBankMapper() {
    }

    public static BloodBank toEntity(BloodBankRequest request) {

        BloodBank bloodBank = new BloodBank();

        bloodBank.setName(request.getName());
        bloodBank.setAddress(request.getAddress());
        bloodBank.setCity(request.getCity());
        bloodBank.setLatitude(request.getLatitude());
        bloodBank.setLongitude(request.getLongitude());
        bloodBank.setPhoneNumber(request.getPhoneNumber());
        bloodBank.setBloodGroup(request.getBloodGroup());
        bloodBank.setUnitsAvailable(request.getUnitsAvailable());
        bloodBank.setAvailable24Hours(request.getAvailable24Hours());

        return bloodBank;
    }

    public static BloodBankResponse toResponse(BloodBank bloodBank) {

        BloodBankResponse response = new BloodBankResponse();

        response.setId(bloodBank.getId());
        response.setName(bloodBank.getName());
        response.setAddress(bloodBank.getAddress());
        response.setCity(bloodBank.getCity());
        response.setLatitude(bloodBank.getLatitude());
        response.setLongitude(bloodBank.getLongitude());
        response.setPhoneNumber(bloodBank.getPhoneNumber());
        response.setBloodGroup(bloodBank.getBloodGroup());
        response.setUnitsAvailable(bloodBank.getUnitsAvailable());
        response.setAvailable24Hours(bloodBank.getAvailable24Hours());
        response.setCreatedAt(bloodBank.getCreatedAt());

        return response;
    }

    public static void updateEntity(
            BloodBank bloodBank,
            BloodBankRequest request) {

        bloodBank.setName(request.getName());
        bloodBank.setAddress(request.getAddress());
        bloodBank.setCity(request.getCity());
        bloodBank.setLatitude(request.getLatitude());
        bloodBank.setLongitude(request.getLongitude());
        bloodBank.setPhoneNumber(request.getPhoneNumber());
        bloodBank.setBloodGroup(request.getBloodGroup());
        bloodBank.setUnitsAvailable(request.getUnitsAvailable());
        bloodBank.setAvailable24Hours(request.getAvailable24Hours());
    }
}
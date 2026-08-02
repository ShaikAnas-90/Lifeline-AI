package com.lifelineai.mapper;

import com.lifelineai.dto.hospital.HospitalRequest;
import com.lifelineai.dto.hospital.HospitalResponse;
import com.lifelineai.model.entity.Hospital;

public final class HospitalMapper {

    private HospitalMapper() {
    }

    public static Hospital toEntity(HospitalRequest request) {

        Hospital hospital = new Hospital();

        hospital.setName(request.getName());
        hospital.setAddress(request.getAddress());
        hospital.setCity(request.getCity());
        hospital.setLatitude(request.getLatitude());
        hospital.setLongitude(request.getLongitude());
        hospital.setPhoneNumber(request.getPhoneNumber());
        hospital.setEmergencyAvailable(request.getEmergencyAvailable());
        hospital.setOpen24Hours(request.getOpen24Hours());

        return hospital;
    }

    public static HospitalResponse toResponse(Hospital hospital) {

        HospitalResponse response = new HospitalResponse();

        response.setId(hospital.getId());
        response.setName(hospital.getName());
        response.setAddress(hospital.getAddress());
        response.setCity(hospital.getCity());
        response.setLatitude(hospital.getLatitude());
        response.setLongitude(hospital.getLongitude());
        response.setPhoneNumber(hospital.getPhoneNumber());
        response.setEmergencyAvailable(hospital.getEmergencyAvailable());
        response.setOpen24Hours(hospital.getOpen24Hours());
        response.setCreatedAt(hospital.getCreatedAt());

        return response;
    }

    public static void updateEntity(
            Hospital hospital,
            HospitalRequest request) {

        hospital.setName(request.getName());
        hospital.setAddress(request.getAddress());
        hospital.setCity(request.getCity());
        hospital.setLatitude(request.getLatitude());
        hospital.setLongitude(request.getLongitude());
        hospital.setPhoneNumber(request.getPhoneNumber());
        hospital.setEmergencyAvailable(request.getEmergencyAvailable());
        hospital.setOpen24Hours(request.getOpen24Hours());
    }
}
package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;

import com.lifelineai.dto.hospital.HospitalRequest;
import com.lifelineai.dto.hospital.HospitalResponse;

public interface HospitalService {

    HospitalResponse createHospital(HospitalRequest request);

    List<HospitalResponse> getAllHospitals();

    Page<HospitalResponse> searchHospitals(
            int page,
            int size,
            String sortBy,
            String direction,
            String city,
            Boolean emergencyAvailable,
            Boolean open24Hours,
            String search);

    HospitalResponse getHospitalById(UUID hospitalId);

    List<HospitalResponse> getHospitalsByCity(String city);

    HospitalResponse updateHospital(
            UUID hospitalId,
            HospitalRequest request);

    void deleteHospital(UUID hospitalId);
}
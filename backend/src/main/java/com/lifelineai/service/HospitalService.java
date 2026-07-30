package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.dto.hospital.HospitalRequest;
import com.lifelineai.dto.hospital.HospitalResponse;

public interface HospitalService {

    HospitalResponse createHospital(HospitalRequest request);

    List<HospitalResponse> getAllHospitals();

    HospitalResponse getHospitalById(UUID hospitalId);

    List<HospitalResponse> getHospitalsByCity(String city);
}
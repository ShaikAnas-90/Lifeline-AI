package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.dto.request.DoctorRequest;
import com.lifelineai.dto.response.DoctorResponse;

public interface DoctorService {

    DoctorResponse createDoctor(DoctorRequest request);

    List<DoctorResponse> getAllDoctors();

    DoctorResponse getDoctorById(UUID doctorId);

    List<DoctorResponse> getDoctorsByHospital(UUID hospitalId);

    List<DoctorResponse> getDoctorsBySpecialization(String specialization);

    DoctorResponse updateDoctor(UUID doctorId, DoctorRequest request);

    void deleteDoctor(UUID doctorId);
}
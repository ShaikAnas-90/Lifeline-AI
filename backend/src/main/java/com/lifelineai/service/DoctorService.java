package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;

import com.lifelineai.dto.request.DoctorRequest;
import com.lifelineai.dto.response.DoctorResponse;

public interface DoctorService {

    DoctorResponse createDoctor(DoctorRequest request);

    List<DoctorResponse> getAllDoctors();

    Page<DoctorResponse> searchDoctors(
            int page,
            int size,
            String sortBy,
            String direction,
            String specialization,
            UUID hospitalId,
            Boolean available,
            String search);

    DoctorResponse getDoctorById(UUID doctorId);

    List<DoctorResponse> getDoctorsByHospital(UUID hospitalId);

    List<DoctorResponse> getDoctorsBySpecialization(String specialization);

    DoctorResponse updateDoctor(UUID doctorId, DoctorRequest request);

    void deleteDoctor(UUID doctorId);
}
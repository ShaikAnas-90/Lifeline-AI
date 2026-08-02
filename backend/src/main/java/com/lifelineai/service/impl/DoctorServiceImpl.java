package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.lifelineai.dto.request.DoctorRequest;
import com.lifelineai.dto.response.DoctorResponse;
import com.lifelineai.exception.BusinessException;
import com.lifelineai.exception.ResourceNotFoundException;
import com.lifelineai.mapper.DoctorMapper;
import com.lifelineai.model.entity.Doctor;
import com.lifelineai.model.entity.Hospital;
import com.lifelineai.repository.DoctorRepository;
import com.lifelineai.repository.HospitalRepository;
import com.lifelineai.service.DoctorService;
import com.lifelineai.specification.DoctorSpecification;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final HospitalRepository hospitalRepository;

    public DoctorServiceImpl(
            DoctorRepository doctorRepository,
            HospitalRepository hospitalRepository) {

        this.doctorRepository = doctorRepository;
        this.hospitalRepository = hospitalRepository;
    }

    @Override
    public DoctorResponse createDoctor(DoctorRequest request) {

        if (doctorRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Doctor email already exists.");
        }

        if (doctorRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new BusinessException("Doctor phone number already exists.");
        }

        Hospital hospital = hospitalRepository.findById(request.getHospitalId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hospital not found."));

        Doctor doctor = DoctorMapper.toEntity(request, hospital);

        doctor = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(doctor);
    }

    @Override
    public List<DoctorResponse> getAllDoctors() {

        return doctorRepository.findAllByOrderByFullNameAsc()
                .stream()
                .map(DoctorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Page<DoctorResponse> searchDoctors(
            int page,
            int size,
            String sortBy,
            String direction,
            String specialization,
            UUID hospitalId,
            Boolean available,
            String search) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return doctorRepository.findAll(
                DoctorSpecification.filterDoctors(
                        specialization,
                        hospitalId,
                        available,
                        search),
                pageable)
                .map(DoctorMapper::toResponse);
    }

    @Override
    public DoctorResponse getDoctorById(UUID doctorId) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found."));

        return DoctorMapper.toResponse(doctor);
    }

    @Override
    public List<DoctorResponse> getDoctorsByHospital(UUID hospitalId) {

        return doctorRepository.findAllByHospitalIdOrderByFullNameAsc(hospitalId)
                .stream()
                .map(DoctorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<DoctorResponse> getDoctorsBySpecialization(String specialization) {

        return doctorRepository
                .findAllBySpecializationIgnoreCaseOrderByFullNameAsc(specialization)
                .stream()
                .map(DoctorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DoctorResponse updateDoctor(
            UUID doctorId,
            DoctorRequest request) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found."));

        Hospital hospital = hospitalRepository.findById(request.getHospitalId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hospital not found."));

        DoctorMapper.updateEntity(doctor, request, hospital);

        doctor = doctorRepository.save(doctor);

        return DoctorMapper.toResponse(doctor);
    }

    @Override
    public void deleteDoctor(UUID doctorId) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found."));

        doctorRepository.delete(doctor);
    }
}
package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.lifelineai.dto.hospital.HospitalRequest;
import com.lifelineai.dto.hospital.HospitalResponse;
import com.lifelineai.exception.BusinessException;
import com.lifelineai.exception.ResourceNotFoundException;
import com.lifelineai.mapper.HospitalMapper;
import com.lifelineai.model.entity.Hospital;
import com.lifelineai.repository.HospitalRepository;
import com.lifelineai.service.HospitalService;
import com.lifelineai.specification.HospitalSpecification;

@Service
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepository hospitalRepository;

    public HospitalServiceImpl(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;
    }

    @Override
    public HospitalResponse createHospital(HospitalRequest request) {

        Hospital hospital = HospitalMapper.toEntity(request);

        hospital = hospitalRepository.save(hospital);

        return HospitalMapper.toResponse(hospital);
    }

    @Override
    public List<HospitalResponse> getAllHospitals() {

        return hospitalRepository.findAllByOrderByNameAsc()
                .stream()
                .map(HospitalMapper::toResponse)
                .toList();
    }

    @Override
    public Page<HospitalResponse> searchHospitals(
            int page,
            int size,
            String sortBy,
            String direction,
            String city,
            Boolean emergencyAvailable,
            Boolean open24Hours,
            String search) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return hospitalRepository.findAll(
                HospitalSpecification.filterHospitals(
                        city,
                        emergencyAvailable,
                        open24Hours,
                        search),
                pageable)
                .map(HospitalMapper::toResponse);
    }

    @Override
    public HospitalResponse getHospitalById(UUID hospitalId) {

        Hospital hospital = hospitalRepository.findById(hospitalId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hospital not found."));

        return HospitalMapper.toResponse(hospital);
    }

    @Override
    public List<HospitalResponse> getHospitalsByCity(String city) {

        return hospitalRepository.findAllByCityIgnoreCaseOrderByNameAsc(city)
                .stream()
                .map(HospitalMapper::toResponse)
                .toList();
    }

    @Override
    public HospitalResponse updateHospital(
            UUID hospitalId,
            HospitalRequest request) {

        Hospital hospital = hospitalRepository.findById(hospitalId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hospital not found."));

        HospitalMapper.updateEntity(hospital, request);

        hospital = hospitalRepository.save(hospital);

        return HospitalMapper.toResponse(hospital);
    }

    @Override
    public void deleteHospital(UUID hospitalId) {

        Hospital hospital = hospitalRepository.findById(hospitalId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hospital not found."));

        hospitalRepository.delete(hospital);
    }
}
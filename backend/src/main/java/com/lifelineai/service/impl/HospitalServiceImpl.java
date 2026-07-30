package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.lifelineai.dto.hospital.HospitalRequest;
import com.lifelineai.dto.hospital.HospitalResponse;
import com.lifelineai.exception.BusinessException;
import com.lifelineai.mapper.HospitalMapper;
import com.lifelineai.model.entity.Hospital;
import com.lifelineai.repository.HospitalRepository;
import com.lifelineai.service.HospitalService;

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
    public HospitalResponse getHospitalById(UUID hospitalId) {

        Hospital hospital = hospitalRepository.findById(hospitalId)
                .orElseThrow(() -> new BusinessException("Hospital not found"));

        return HospitalMapper.toResponse(hospital);
    }

    @Override
    public List<HospitalResponse> getHospitalsByCity(String city) {

        return hospitalRepository.findAllByCityIgnoreCaseOrderByNameAsc(city)
                .stream()
                .map(HospitalMapper::toResponse)
                .toList();
    }
}
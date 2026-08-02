package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.lifelineai.dto.request.BloodBankRequest;
import com.lifelineai.dto.response.BloodBankResponse;
import com.lifelineai.model.entity.BloodBank;
import com.lifelineai.mapper.BloodBankMapper;
import com.lifelineai.repository.BloodBankRepository;
import com.lifelineai.service.BloodBankService;
import com.lifelineai.exception.ResourceNotFoundException;

@Service
public class BloodBankServiceImpl implements BloodBankService {

    private final BloodBankRepository bloodBankRepository;

    public BloodBankServiceImpl(BloodBankRepository bloodBankRepository) {
        this.bloodBankRepository = bloodBankRepository;
    }

    @Override
    public BloodBankResponse createBloodBank(BloodBankRequest request) {

        BloodBank bloodBank = BloodBankMapper.toEntity(request);

        bloodBank = bloodBankRepository.save(bloodBank);

        return BloodBankMapper.toResponse(bloodBank);
    }

    @Override
    public List<BloodBankResponse> getAllBloodBanks() {

        return bloodBankRepository.findAllByOrderByNameAsc()
                .stream()
                .map(BloodBankMapper::toResponse)
                .toList();
    }

    @Override
    public BloodBankResponse getBloodBankById(UUID bloodBankId) {

        BloodBank bloodBank = bloodBankRepository.findById(bloodBankId)
                .orElseThrow(() -> new ResourceNotFoundException("Blood bank not found"));

        return BloodBankMapper.toResponse(bloodBank);
    }

    @Override
    public List<BloodBankResponse> getBloodBanksByCity(String city) {

        return bloodBankRepository.findAllByCityIgnoreCaseOrderByNameAsc(city)
                .stream()
                .map(BloodBankMapper::toResponse)
                .toList();
    }

    @Override
    public List<BloodBankResponse> getBloodBanksByBloodGroup(String bloodGroup) {

        return bloodBankRepository.findAllByBloodGroupIgnoreCaseOrderByNameAsc(bloodGroup)
                .stream()
                .map(BloodBankMapper::toResponse)
                .toList();
    }

    @Override
    public List<BloodBankResponse> getBloodBanksByCityAndBloodGroup(
            String city,
            String bloodGroup) {

        return bloodBankRepository
                .findAllByCityIgnoreCaseAndBloodGroupIgnoreCaseOrderByNameAsc(
                        city,
                        bloodGroup)
                .stream()
                .map(BloodBankMapper::toResponse)
                .toList();
    }
}
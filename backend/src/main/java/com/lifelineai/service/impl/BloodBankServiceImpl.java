package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.lifelineai.dto.request.BloodBankRequest;
import com.lifelineai.dto.response.BloodBankResponse;
import com.lifelineai.exception.ResourceNotFoundException;
import com.lifelineai.mapper.BloodBankMapper;
import com.lifelineai.model.entity.BloodBank;
import com.lifelineai.repository.BloodBankRepository;
import com.lifelineai.service.BloodBankService;
import com.lifelineai.specification.BloodBankSpecification;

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
    public Page<BloodBankResponse> searchBloodBanks(
            int page,
            int size,
            String sortBy,
            String direction,
            String city,
            String bloodGroup,
            Boolean available,
            String search) {

        Sort sort = direction.equalsIgnoreCase("DESC")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return bloodBankRepository.findAll(
                BloodBankSpecification.filterBloodBanks(
                        city,
                        bloodGroup,
                        available,
                        search),
                pageable)
                .map(BloodBankMapper::toResponse);
    }

    @Override
    public BloodBankResponse getBloodBankById(UUID bloodBankId) {

        BloodBank bloodBank = bloodBankRepository.findById(bloodBankId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Blood bank not found."));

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

    @Override
    public BloodBankResponse updateBloodBank(
            UUID bloodBankId,
            BloodBankRequest request) {

        BloodBank bloodBank = bloodBankRepository.findById(bloodBankId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Blood bank not found."));

        BloodBankMapper.updateEntity(bloodBank, request);

        bloodBank = bloodBankRepository.save(bloodBank);

        return BloodBankMapper.toResponse(bloodBank);
    }

    @Override
    public void deleteBloodBank(UUID bloodBankId) {

        BloodBank bloodBank = bloodBankRepository.findById(bloodBankId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Blood bank not found."));

        bloodBankRepository.delete(bloodBank);
    }
}
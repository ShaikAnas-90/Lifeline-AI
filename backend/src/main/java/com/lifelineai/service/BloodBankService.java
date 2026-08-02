package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;

import com.lifelineai.dto.request.BloodBankRequest;
import com.lifelineai.dto.response.BloodBankResponse;

public interface BloodBankService {

    BloodBankResponse createBloodBank(BloodBankRequest request);

    List<BloodBankResponse> getAllBloodBanks();

    Page<BloodBankResponse> searchBloodBanks(
            int page,
            int size,
            String sortBy,
            String direction,
            String city,
            String bloodGroup,
            Boolean available,
            String search);

    BloodBankResponse getBloodBankById(UUID bloodBankId);

    List<BloodBankResponse> getBloodBanksByCity(String city);

    List<BloodBankResponse> getBloodBanksByBloodGroup(String bloodGroup);

    List<BloodBankResponse> getBloodBanksByCityAndBloodGroup(
            String city,
            String bloodGroup);

    BloodBankResponse updateBloodBank(
            UUID bloodBankId,
            BloodBankRequest request);

    void deleteBloodBank(UUID bloodBankId);
}
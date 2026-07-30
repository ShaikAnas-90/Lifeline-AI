package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.dto.request.BloodBankRequest;
import com.lifelineai.dto.response.BloodBankResponse;

public interface BloodBankService {

    BloodBankResponse createBloodBank(BloodBankRequest request);

    List<BloodBankResponse> getAllBloodBanks();

    BloodBankResponse getBloodBankById(UUID bloodBankId);

    List<BloodBankResponse> getBloodBanksByCity(String city);

    List<BloodBankResponse> getBloodBanksByBloodGroup(String bloodGroup);

    List<BloodBankResponse> getBloodBanksByCityAndBloodGroup(
            String city,
            String bloodGroup
    );
}
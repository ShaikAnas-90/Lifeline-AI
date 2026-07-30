package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.BloodBankRequest;
import com.lifelineai.dto.response.BloodBankResponse;
import com.lifelineai.service.BloodBankService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/bloodbanks")
public class BloodBankController {

    private final BloodBankService bloodBankService;

    public BloodBankController(BloodBankService bloodBankService) {
        this.bloodBankService = bloodBankService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BloodBankResponse createBloodBank(
            @Valid @RequestBody BloodBankRequest request) {

        return bloodBankService.createBloodBank(request);
    }

    @GetMapping
    public List<BloodBankResponse> getAllBloodBanks() {
        return bloodBankService.getAllBloodBanks();
    }

    @GetMapping("/{bloodBankId}")
    public BloodBankResponse getBloodBankById(
            @PathVariable UUID bloodBankId) {

        return bloodBankService.getBloodBankById(bloodBankId);
    }

    @GetMapping("/city/{city}")
    public List<BloodBankResponse> getBloodBanksByCity(
            @PathVariable String city) {

        return bloodBankService.getBloodBanksByCity(city);
    }

    @GetMapping("/group/{bloodGroup}")
    public List<BloodBankResponse> getBloodBanksByBloodGroup(
            @PathVariable String bloodGroup) {

        return bloodBankService.getBloodBanksByBloodGroup(bloodGroup);
    }

    @GetMapping("/search")
    public List<BloodBankResponse> searchBloodBanks(
            @RequestParam String city,
            @RequestParam String bloodGroup) {

        return bloodBankService.getBloodBanksByCityAndBloodGroup(
                city,
                bloodGroup
        );
    }
}
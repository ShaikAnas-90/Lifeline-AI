package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.BloodBankRequest;
import com.lifelineai.dto.response.BloodBankResponse;
import com.lifelineai.service.BloodBankService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/bloodbanks")
@Tag(
        name = "Blood Banks",
        description = "APIs for managing blood banks and searching blood availability."
)
public class BloodBankController {

    private final BloodBankService bloodBankService;

    public BloodBankController(BloodBankService bloodBankService) {
        this.bloodBankService = bloodBankService;
    }

    @Operation(summary = "Create Blood Bank")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BloodBankResponse createBloodBank(
            @Valid
            @RequestBody
            BloodBankRequest request) {

        return bloodBankService.createBloodBank(request);
    }

    @Operation(summary = "Get All Blood Banks")
    @GetMapping
    public List<BloodBankResponse> getAllBloodBanks() {

        return bloodBankService.getAllBloodBanks();
    }

    @Operation(summary = "Search Blood Banks")
    @GetMapping("/search")
    public Page<BloodBankResponse> searchBloodBanks(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "name")
            String sortBy,

            @RequestParam(defaultValue = "ASC")
            String direction,

            @RequestParam(required = false)
            String city,

            @RequestParam(required = false)
            String bloodGroup,

            @RequestParam(required = false)
            Boolean available,

            @RequestParam(required = false)
            String search) {

        return bloodBankService.searchBloodBanks(
                page,
                size,
                sortBy,
                direction,
                city,
                bloodGroup,
                available,
                search);
    }

    @Operation(summary = "Get Blood Bank By ID")
    @GetMapping("/{bloodBankId}")
    public BloodBankResponse getBloodBankById(
            @PathVariable UUID bloodBankId) {

        return bloodBankService.getBloodBankById(bloodBankId);
    }

    @Operation(summary = "Get Blood Banks By City")
    @GetMapping("/city/{city}")
    public List<BloodBankResponse> getBloodBanksByCity(
            @PathVariable String city) {

        return bloodBankService.getBloodBanksByCity(city);
    }

    @Operation(summary = "Get Blood Banks By Blood Group")
    @GetMapping("/group/{bloodGroup}")
    public List<BloodBankResponse> getBloodBanksByBloodGroup(
            @PathVariable String bloodGroup) {

        return bloodBankService.getBloodBanksByBloodGroup(bloodGroup);
    }

    @Operation(summary = "Update Blood Bank")
    @PutMapping("/{bloodBankId}")
    public BloodBankResponse updateBloodBank(

            @PathVariable UUID bloodBankId,

            @Valid
            @RequestBody
            BloodBankRequest request) {

        return bloodBankService.updateBloodBank(
                bloodBankId,
                request);
    }

    @Operation(summary = "Delete Blood Bank")
    @DeleteMapping("/{bloodBankId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBloodBank(
            @PathVariable UUID bloodBankId) {

        bloodBankService.deleteBloodBank(bloodBankId);
    }
}
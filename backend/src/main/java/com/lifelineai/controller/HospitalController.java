package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.hospital.HospitalRequest;
import com.lifelineai.dto.hospital.HospitalResponse;
import com.lifelineai.service.HospitalService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/hospitals")
@Validated
public class HospitalController {

    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @PostMapping
    public ResponseEntity<HospitalResponse> createHospital(
            @Valid @RequestBody HospitalRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(hospitalService.createHospital(request));
    }

    @GetMapping
    public ResponseEntity<List<HospitalResponse>> getAllHospitals() {

        return ResponseEntity.ok(
                hospitalService.getAllHospitals());
    }

    @GetMapping("/{hospitalId}")
    public ResponseEntity<HospitalResponse> getHospitalById(
            @PathVariable UUID hospitalId) {

        return ResponseEntity.ok(
                hospitalService.getHospitalById(hospitalId));
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<HospitalResponse>> getHospitalsByCity(
            @PathVariable String city) {

        return ResponseEntity.ok(
                hospitalService.getHospitalsByCity(city));
    }
}
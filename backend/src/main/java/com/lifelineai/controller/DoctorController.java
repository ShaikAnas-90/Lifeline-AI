package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.DoctorRequest;
import com.lifelineai.dto.response.DoctorResponse;
import com.lifelineai.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DoctorResponse createDoctor(@Valid @RequestBody DoctorRequest request) {
        return doctorService.createDoctor(request);
    }

    @GetMapping
    public List<DoctorResponse> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{doctorId}")
    public DoctorResponse getDoctorById(@PathVariable UUID doctorId) {
        return doctorService.getDoctorById(doctorId);
    }

    @GetMapping("/hospital/{hospitalId}")
    public List<DoctorResponse> getDoctorsByHospital(@PathVariable UUID hospitalId) {
        return doctorService.getDoctorsByHospital(hospitalId);
    }

    @GetMapping("/specialization/{specialization}")
    public List<DoctorResponse> getDoctorsBySpecialization(
            @PathVariable String specialization) {

        return doctorService.getDoctorsBySpecialization(specialization);
    }

    @PutMapping("/{doctorId}")
    public DoctorResponse updateDoctor(
            @PathVariable UUID doctorId,
            @Valid @RequestBody DoctorRequest request) {

        return doctorService.updateDoctor(doctorId, request);
    }

    @DeleteMapping("/{doctorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDoctor(@PathVariable UUID doctorId) {
        doctorService.deleteDoctor(doctorId);
    }
}
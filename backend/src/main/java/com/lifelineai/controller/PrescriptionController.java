package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.PrescriptionRequest;
import com.lifelineai.dto.response.PrescriptionResponse;
import com.lifelineai.service.PrescriptionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin(origins = "*")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrescriptionResponse createPrescription(
            @Valid @RequestBody PrescriptionRequest request) {

        return prescriptionService.createPrescription(request);
    }

    @GetMapping
    public List<PrescriptionResponse> getAllPrescriptions() {
        return prescriptionService.getAllPrescriptions();
    }

    @GetMapping("/{prescriptionId}")
    public PrescriptionResponse getPrescriptionById(
            @PathVariable UUID prescriptionId) {

        return prescriptionService.getPrescriptionById(prescriptionId);
    }

    @GetMapping("/user/{userId}")
    public List<PrescriptionResponse> getPrescriptionsByUser(
            @PathVariable UUID userId) {

        return prescriptionService.getPrescriptionsByUser(userId);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<PrescriptionResponse> getPrescriptionsByDoctor(
            @PathVariable UUID doctorId) {

        return prescriptionService.getPrescriptionsByDoctor(doctorId);
    }

    @PutMapping("/{prescriptionId}")
    public PrescriptionResponse updatePrescription(
            @PathVariable UUID prescriptionId,
            @Valid @RequestBody PrescriptionRequest request) {

        return prescriptionService.updatePrescription(
                prescriptionId,
                request);
    }

    @DeleteMapping("/{prescriptionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePrescription(
            @PathVariable UUID prescriptionId) {

        prescriptionService.deletePrescription(prescriptionId);
    }
}
package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.dto.request.PrescriptionRequest;
import com.lifelineai.dto.response.PrescriptionResponse;

public interface PrescriptionService {

    PrescriptionResponse createPrescription(PrescriptionRequest request);

    List<PrescriptionResponse> getAllPrescriptions();

    PrescriptionResponse getPrescriptionById(UUID prescriptionId);

    List<PrescriptionResponse> getPrescriptionsByUser(UUID userId);

    List<PrescriptionResponse> getPrescriptionsByDoctor(UUID doctorId);

    PrescriptionResponse updatePrescription(UUID prescriptionId,
                                            PrescriptionRequest request);

    void deletePrescription(UUID prescriptionId);
}
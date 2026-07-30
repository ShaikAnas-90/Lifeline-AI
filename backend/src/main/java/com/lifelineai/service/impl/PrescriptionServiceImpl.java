package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lifelineai.dto.request.PrescriptionRequest;
import com.lifelineai.dto.response.PrescriptionResponse;
import com.lifelineai.mapper.PrescriptionMapper;
import com.lifelineai.model.entity.Appointment;
import com.lifelineai.model.entity.Doctor;
import com.lifelineai.model.entity.Prescription;
import com.lifelineai.model.entity.User;
import com.lifelineai.repository.AppointmentRepository;
import com.lifelineai.repository.DoctorRepository;
import com.lifelineai.repository.PrescriptionRepository;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.PrescriptionService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final PrescriptionMapper prescriptionMapper;

    public PrescriptionServiceImpl(
            PrescriptionRepository prescriptionRepository,
            AppointmentRepository appointmentRepository,
            DoctorRepository doctorRepository,
            UserRepository userRepository,
            PrescriptionMapper prescriptionMapper) {

        this.prescriptionRepository = prescriptionRepository;
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
        this.prescriptionMapper = prescriptionMapper;
    }

    @Override
    public PrescriptionResponse createPrescription(PrescriptionRequest request) {

        Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Prescription prescription = prescriptionMapper.toEntity(
                request,
                appointment,
                doctor,
                user);

        prescription = prescriptionRepository.save(prescription);

        return prescriptionMapper.toResponse(prescription);
    }

    @Override
    public List<PrescriptionResponse> getAllPrescriptions() {
        return prescriptionRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(prescriptionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PrescriptionResponse getPrescriptionById(UUID prescriptionId) {

        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new EntityNotFoundException("Prescription not found"));

        return prescriptionMapper.toResponse(prescription);
    }

    @Override
    public List<PrescriptionResponse> getPrescriptionsByUser(UUID userId) {

        return prescriptionRepository.findAllByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(prescriptionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionResponse> getPrescriptionsByDoctor(UUID doctorId) {

        return prescriptionRepository.findAllByDoctorIdOrderByCreatedAtDesc(doctorId)
                .stream()
                .map(prescriptionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PrescriptionResponse updatePrescription(UUID prescriptionId,
                                                   PrescriptionRequest request) {

        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new EntityNotFoundException("Prescription not found"));

        Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        prescriptionMapper.updateEntity(
                prescription,
                request,
                appointment,
                doctor,
                user);

        prescription = prescriptionRepository.save(prescription);

        return prescriptionMapper.toResponse(prescription);
    }

    @Override
    public void deletePrescription(UUID prescriptionId) {

        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new EntityNotFoundException("Prescription not found"));

        prescriptionRepository.delete(prescription);
    }
}
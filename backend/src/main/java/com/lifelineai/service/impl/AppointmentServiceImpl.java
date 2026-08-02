package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lifelineai.dto.request.AppointmentRequest;
import com.lifelineai.dto.response.AppointmentResponse;
import com.lifelineai.mapper.AppointmentMapper;
import com.lifelineai.model.entity.Appointment;
import com.lifelineai.model.entity.AppointmentStatus;
import com.lifelineai.model.entity.Doctor;
import com.lifelineai.model.entity.User;
import com.lifelineai.repository.AppointmentRepository;
import com.lifelineai.repository.DoctorRepository;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.AppointmentService;
import com.lifelineai.exception.ResourceNotFoundException;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  UserRepository userRepository,
                                  DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
        this.doctorRepository = doctorRepository;
    }

    @Override
    public AppointmentResponse createAppointment(AppointmentRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found."));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found."));
        Appointment appointment = AppointmentMapper.toEntity(request, user, doctor);
        appointment.setStatus(AppointmentStatus.PENDING);
        return AppointmentMapper.toResponse(appointmentRepository.save(appointment));
    }

    @Override
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAllByOrderByAppointmentDateAscAppointmentTimeAsc()
                .stream().map(AppointmentMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public AppointmentResponse getAppointmentById(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found."));
        return AppointmentMapper.toResponse(appointment);
    }

    @Override
    public List<AppointmentResponse> getAppointmentsByUser(UUID userId) {
        return appointmentRepository.findAllByUserIdOrderByAppointmentDateDescAppointmentTimeDesc(userId)
                .stream().map(AppointmentMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponse> getAppointmentsByDoctor(UUID doctorId) {
        return appointmentRepository.findAllByDoctorIdOrderByAppointmentDateAscAppointmentTimeAsc(doctorId)
                .stream().map(AppointmentMapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public AppointmentResponse updateAppointment(UUID appointmentId, AppointmentRequest request) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found."));
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found."));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found."));
        AppointmentMapper.updateEntity(appointment, request, user, doctor);
        return AppointmentMapper.toResponse(appointmentRepository.save(appointment));
    }

    @Override
    public AppointmentResponse confirmAppointment(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found."));
        appointment.setStatus(AppointmentStatus.CONFIRMED);
        return AppointmentMapper.toResponse(appointmentRepository.save(appointment));
    }

    @Override
    public AppointmentResponse completeAppointment(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found."));
        appointment.setStatus(AppointmentStatus.COMPLETED);
        return AppointmentMapper.toResponse(appointmentRepository.save(appointment));
    }

    @Override
    public AppointmentResponse cancelAppointment(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found."));
        appointment.setStatus(AppointmentStatus.CANCELLED);
        return AppointmentMapper.toResponse(appointmentRepository.save(appointment));
    }

    @Override
    public void deleteAppointment(UUID appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found."));
        appointmentRepository.delete(appointment);
    }
}
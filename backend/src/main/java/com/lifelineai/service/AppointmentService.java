package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.dto.request.AppointmentRequest;
import com.lifelineai.dto.response.AppointmentResponse;

public interface AppointmentService {

    AppointmentResponse createAppointment(AppointmentRequest request);

    List<AppointmentResponse> getAllAppointments();

    AppointmentResponse getAppointmentById(UUID appointmentId);

    List<AppointmentResponse> getAppointmentsByUser(UUID userId);

    List<AppointmentResponse> getAppointmentsByDoctor(UUID doctorId);

    AppointmentResponse updateAppointment(UUID appointmentId, AppointmentRequest request);

    AppointmentResponse confirmAppointment(UUID appointmentId);

    AppointmentResponse completeAppointment(UUID appointmentId);

    AppointmentResponse cancelAppointment(UUID appointmentId);

    void deleteAppointment(UUID appointmentId);
}
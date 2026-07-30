package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.AppointmentRequest;
import com.lifelineai.dto.response.AppointmentResponse;
import com.lifelineai.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentResponse createAppointment(
            @Valid @RequestBody AppointmentRequest request) {

        return appointmentService.createAppointment(request);
    }

    @GetMapping
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/{appointmentId}")
    public AppointmentResponse getAppointmentById(
            @PathVariable UUID appointmentId) {

        return appointmentService.getAppointmentById(appointmentId);
    }

    @GetMapping("/user/{userId}")
    public List<AppointmentResponse> getAppointmentsByUser(
            @PathVariable UUID userId) {

        return appointmentService.getAppointmentsByUser(userId);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentResponse> getAppointmentsByDoctor(
            @PathVariable UUID doctorId) {

        return appointmentService.getAppointmentsByDoctor(doctorId);
    }

    @PutMapping("/{appointmentId}")
    public AppointmentResponse updateAppointment(
            @PathVariable UUID appointmentId,
            @Valid @RequestBody AppointmentRequest request) {

        return appointmentService.updateAppointment(appointmentId, request);
    }

    @PatchMapping("/{appointmentId}/confirm")
    public AppointmentResponse confirmAppointment(
            @PathVariable UUID appointmentId) {

        return appointmentService.confirmAppointment(appointmentId);
    }

    @PatchMapping("/{appointmentId}/complete")
    public AppointmentResponse completeAppointment(
            @PathVariable UUID appointmentId) {

        return appointmentService.completeAppointment(appointmentId);
    }

    @PatchMapping("/{appointmentId}/cancel")
    public AppointmentResponse cancelAppointment(
            @PathVariable UUID appointmentId) {

        return appointmentService.cancelAppointment(appointmentId);
    }

    @DeleteMapping("/{appointmentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAppointment(
            @PathVariable UUID appointmentId) {

        appointmentService.deleteAppointment(appointmentId);
    }
}
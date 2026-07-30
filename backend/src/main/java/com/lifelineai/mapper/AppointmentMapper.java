package com.lifelineai.mapper;

import com.lifelineai.dto.request.AppointmentRequest;
import com.lifelineai.dto.response.AppointmentResponse;
import com.lifelineai.model.entity.Appointment;
import com.lifelineai.model.entity.Doctor;
import com.lifelineai.model.entity.User;

public class AppointmentMapper {

    private AppointmentMapper() {
    }

    public static Appointment toEntity(AppointmentRequest request, User user, Doctor doctor) {

        Appointment appointment = new Appointment();

        appointment.setUser(user);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setReason(request.getReason());
        appointment.setNotes(request.getNotes());

        return appointment;
    }

    public static AppointmentResponse toResponse(Appointment appointment) {

        AppointmentResponse response = new AppointmentResponse();

        response.setId(appointment.getId());

        response.setUserId(appointment.getUser().getId());
        response.setUserName(appointment.getUser().getFullName());

        response.setDoctorId(appointment.getDoctor().getId());
        response.setDoctorName(appointment.getDoctor().getFullName());
        response.setSpecialization(appointment.getDoctor().getSpecialization());

        response.setHospitalId(appointment.getDoctor().getHospital().getId());
        response.setHospitalName(appointment.getDoctor().getHospital().getName());

        response.setAppointmentDate(appointment.getAppointmentDate());
        response.setAppointmentTime(appointment.getAppointmentTime());

        response.setReason(appointment.getReason());
        response.setNotes(appointment.getNotes());

        response.setStatus(appointment.getStatus());

        response.setConsultationFee(appointment.getDoctor().getConsultationFee());

        response.setCreatedAt(appointment.getCreatedAt());

        return response;
    }

    public static void updateEntity(
            Appointment appointment,
            AppointmentRequest request,
            User user,
            Doctor doctor) {

        appointment.setUser(user);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setReason(request.getReason());
        appointment.setNotes(request.getNotes());
    }
}
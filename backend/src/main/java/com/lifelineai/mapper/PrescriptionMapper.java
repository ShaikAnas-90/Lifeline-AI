package com.lifelineai.mapper;

import org.springframework.stereotype.Component;

import com.lifelineai.dto.request.PrescriptionRequest;
import com.lifelineai.dto.response.PrescriptionResponse;
import com.lifelineai.model.entity.Appointment;
import com.lifelineai.model.entity.Doctor;
import com.lifelineai.model.entity.Prescription;
import com.lifelineai.model.entity.User;

@Component
public class PrescriptionMapper {

    public Prescription toEntity(PrescriptionRequest request,
                                 Appointment appointment,
                                 Doctor doctor,
                                 User user) {

        Prescription prescription = new Prescription();

        prescription.setAppointment(appointment);
        prescription.setDoctor(doctor);
        prescription.setUser(user);
        prescription.setDiagnosis(request.getDiagnosis());
        prescription.setMedicines(request.getMedicines());
        prescription.setInstructions(request.getInstructions());

        return prescription;
    }

    public PrescriptionResponse toResponse(Prescription prescription) {

        PrescriptionResponse response = new PrescriptionResponse();

        response.setId(prescription.getId());

        response.setAppointmentId(
                prescription.getAppointment().getId());

        response.setDoctorId(
                prescription.getDoctor().getId());

        response.setDoctorName(
                prescription.getDoctor().getFullName());

        response.setUserId(
                prescription.getUser().getId());

        response.setUserName(
                prescription.getUser().getFullName());

        response.setDiagnosis(
                prescription.getDiagnosis());

        response.setMedicines(
                prescription.getMedicines());

        response.setInstructions(
                prescription.getInstructions());

        response.setCreatedAt(
                prescription.getCreatedAt());

        return response;
    }

    public void updateEntity(Prescription prescription,
                             PrescriptionRequest request,
                             Appointment appointment,
                             Doctor doctor,
                             User user) {

        prescription.setAppointment(appointment);
        prescription.setDoctor(doctor);
        prescription.setUser(user);
        prescription.setDiagnosis(request.getDiagnosis());
        prescription.setMedicines(request.getMedicines());
        prescription.setInstructions(request.getInstructions());
    }
}
package com.lifelineai.mapper;

import com.lifelineai.dto.request.DoctorRequest;
import com.lifelineai.dto.response.DoctorResponse;
import com.lifelineai.model.entity.Doctor;
import com.lifelineai.model.entity.Hospital;

public final class DoctorMapper {

    private DoctorMapper() {
    }

    public static Doctor toEntity(DoctorRequest request, Hospital hospital) {

        Doctor doctor = new Doctor();

        doctor.setHospital(hospital);
        doctor.setFullName(request.getFullName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setExperienceYears(request.getExperienceYears());
        doctor.setConsultationFee(request.getConsultationFee());
        doctor.setPhoneNumber(request.getPhoneNumber());
        doctor.setEmail(request.getEmail());
        doctor.setAvailableStatus(request.getAvailableStatus());

        return doctor;
    }

    public static DoctorResponse toResponse(Doctor doctor) {

        DoctorResponse response = new DoctorResponse();

        response.setId(doctor.getId());

        if (doctor.getHospital() != null) {
            response.setHospitalId(doctor.getHospital().getId());
            response.setHospitalName(doctor.getHospital().getName());
        }

        response.setFullName(doctor.getFullName());
        response.setSpecialization(doctor.getSpecialization());
        response.setQualification(doctor.getQualification());
        response.setExperienceYears(doctor.getExperienceYears());
        response.setConsultationFee(doctor.getConsultationFee());
        response.setPhoneNumber(doctor.getPhoneNumber());
        response.setEmail(doctor.getEmail());
        response.setAvailableStatus(doctor.getAvailableStatus());
        response.setCreatedAt(doctor.getCreatedAt());

        return response;
    }

    public static void updateEntity(Doctor doctor, DoctorRequest request, Hospital hospital) {

        doctor.setHospital(hospital);
        doctor.setFullName(request.getFullName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setExperienceYears(request.getExperienceYears());
        doctor.setConsultationFee(request.getConsultationFee());
        doctor.setPhoneNumber(request.getPhoneNumber());
        doctor.setEmail(request.getEmail());
        doctor.setAvailableStatus(request.getAvailableStatus());
    }
}
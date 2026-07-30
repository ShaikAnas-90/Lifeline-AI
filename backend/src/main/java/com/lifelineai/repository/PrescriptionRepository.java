package com.lifelineai.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifelineai.model.entity.Prescription;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, UUID> {

    List<Prescription> findAllByOrderByCreatedAtDesc();

    List<Prescription> findAllByUserIdOrderByCreatedAtDesc(UUID userId);

    List<Prescription> findAllByDoctorIdOrderByCreatedAtDesc(UUID doctorId);

    List<Prescription> findAllByAppointmentId(UUID appointmentId);
}
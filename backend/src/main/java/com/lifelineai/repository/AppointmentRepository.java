package com.lifelineai.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifelineai.model.entity.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    List<Appointment> findAllByOrderByAppointmentDateAscAppointmentTimeAsc();

    List<Appointment> findAllByUserIdOrderByAppointmentDateDescAppointmentTimeDesc(UUID userId);

    List<Appointment> findAllByDoctorIdOrderByAppointmentDateAscAppointmentTimeAsc(UUID doctorId);

    List<Appointment> findAllByAppointmentDate(LocalDate appointmentDate);

}
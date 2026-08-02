package com.lifelineai.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.lifelineai.model.entity.Doctor;

@Repository
public interface DoctorRepository
        extends JpaRepository<Doctor, UUID>,
        JpaSpecificationExecutor<Doctor> {

    List<Doctor> findAllByOrderByFullNameAsc();

    Optional<Doctor> findById(UUID id);

    List<Doctor> findAllByHospitalIdOrderByFullNameAsc(UUID hospitalId);

    List<Doctor> findAllBySpecializationIgnoreCaseOrderByFullNameAsc(String specialization);

    List<Doctor> findAllByAvailableStatusTrueOrderByFullNameAsc();

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);
}
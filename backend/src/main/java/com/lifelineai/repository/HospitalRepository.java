package com.lifelineai.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifelineai.model.entity.Hospital;

public interface HospitalRepository extends JpaRepository<Hospital, UUID> {

    List<Hospital> findAllByOrderByNameAsc();

    List<Hospital> findAllByCityIgnoreCaseOrderByNameAsc(String city);

    Optional<Hospital> findById(UUID id);

}
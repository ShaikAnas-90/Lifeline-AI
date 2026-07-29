package com.lifelineai.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifelineai.model.entity.EmergencyCategory;

public interface EmergencyCategoryRepository extends JpaRepository<EmergencyCategory, UUID> {

    Optional<EmergencyCategory> findByCode(String code);
}

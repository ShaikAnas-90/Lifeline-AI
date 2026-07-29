package com.lifelineai.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifelineai.model.entity.MedicalProfile;

public interface MedicalProfileRepository extends JpaRepository<MedicalProfile, UUID> {

    Optional<MedicalProfile> findByUserId(UUID userId);
}

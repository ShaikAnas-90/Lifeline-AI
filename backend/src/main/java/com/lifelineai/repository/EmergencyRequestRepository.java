package com.lifelineai.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifelineai.model.entity.EmergencyRequest;
import com.lifelineai.model.entity.EmergencyStatus;

@Repository
public interface EmergencyRequestRepository extends JpaRepository<EmergencyRequest, UUID> {

    List<EmergencyRequest> findAllByUserIdOrderByCreatedAtDesc(UUID userId);

    Optional<EmergencyRequest> findByIdAndUserId(UUID id, UUID userId);

    List<EmergencyRequest> findAllByStatusOrderByCreatedAtDesc(EmergencyStatus status);
}
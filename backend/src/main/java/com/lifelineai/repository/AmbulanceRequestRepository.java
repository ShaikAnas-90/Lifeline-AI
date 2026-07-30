package com.lifelineai.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifelineai.model.entity.AmbulanceRequest;
import com.lifelineai.model.enums.AmbulanceStatus;

public interface AmbulanceRequestRepository extends JpaRepository<AmbulanceRequest, UUID> {

    List<AmbulanceRequest> findAllByUserIdOrderByRequestedAtDesc(UUID userId);

    Optional<AmbulanceRequest> findByIdAndUserId(UUID id, UUID userId);

    List<AmbulanceRequest> findAllByStatusOrderByRequestedAtDesc(AmbulanceStatus status);

    List<AmbulanceRequest> findAllByHospitalIdOrderByRequestedAtDesc(UUID hospitalId);

}
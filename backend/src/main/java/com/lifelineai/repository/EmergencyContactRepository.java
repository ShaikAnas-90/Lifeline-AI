package com.lifelineai.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifelineai.model.entity.EmergencyContact;

public interface EmergencyContactRepository extends JpaRepository<EmergencyContact, UUID> {

    List<EmergencyContact> findAllByUserIdOrderByPriorityOrderAsc(UUID userId);

    Optional<EmergencyContact> findByIdAndUserId(UUID id, UUID userId);

    boolean existsByUserIdAndPhoneNumber(UUID userId, String phoneNumber);

    List<EmergencyContact> findByUserIdAndPrimaryTrue(UUID userId);

    void deleteByIdAndUserId(UUID id, UUID userId);
}
package com.lifelineai.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifelineai.model.entity.EmergencyProtocol;

public interface EmergencyProtocolRepository extends JpaRepository<EmergencyProtocol, UUID> {

    Optional<EmergencyProtocol> findByCode(String code);

    List<EmergencyProtocol> findAllByCategoryId(UUID categoryId);
}

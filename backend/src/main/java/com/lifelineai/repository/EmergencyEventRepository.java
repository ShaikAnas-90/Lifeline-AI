package com.lifelineai.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifelineai.model.entity.EmergencyEvent;

public interface EmergencyEventRepository extends JpaRepository<EmergencyEvent, UUID> {

    List<EmergencyEvent> findByUserId(UUID userId);

    List<EmergencyEvent> findByStatus(String status);

}
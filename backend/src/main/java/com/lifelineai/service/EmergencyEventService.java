package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.model.entity.EmergencyEvent;

public interface EmergencyEventService {

    EmergencyEvent createEmergencyEvent(EmergencyEvent emergencyEvent);

    EmergencyEvent getEmergencyEventById(UUID id);

    List<EmergencyEvent> getAllEmergencyEvents();

    List<EmergencyEvent> getEventsByUser(UUID userId);

    List<EmergencyEvent> getEventsByStatus(String status);

    EmergencyEvent updateEmergencyEvent(UUID id, EmergencyEvent emergencyEvent);

    void deleteEmergencyEvent(UUID id);
}
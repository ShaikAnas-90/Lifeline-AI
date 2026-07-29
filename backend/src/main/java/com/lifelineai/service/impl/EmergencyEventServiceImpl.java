package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.lifelineai.model.entity.EmergencyEvent;
import com.lifelineai.repository.EmergencyEventRepository;
import com.lifelineai.service.EmergencyEventService;

@Service
public class EmergencyEventServiceImpl implements EmergencyEventService {

    private final EmergencyEventRepository emergencyEventRepository;

    public EmergencyEventServiceImpl(EmergencyEventRepository emergencyEventRepository) {
        this.emergencyEventRepository = emergencyEventRepository;
    }

    @Override
    public EmergencyEvent createEmergencyEvent(EmergencyEvent emergencyEvent) {
        return emergencyEventRepository.save(emergencyEvent);
    }

    @Override
    public EmergencyEvent getEmergencyEventById(UUID id) {
        return emergencyEventRepository.findById(id).orElse(null);
    }

    @Override
    public List<EmergencyEvent> getAllEmergencyEvents() {
        return emergencyEventRepository.findAll();
    }

    @Override
    public List<EmergencyEvent> getEventsByUser(UUID userId) {
        return emergencyEventRepository.findByUserId(userId);
    }

    @Override
    public List<EmergencyEvent> getEventsByStatus(String status) {
        return emergencyEventRepository.findByStatus(status);
    }

    @Override
    public EmergencyEvent updateEmergencyEvent(UUID id, EmergencyEvent emergencyEvent) {
        emergencyEvent.setId(id);
        return emergencyEventRepository.save(emergencyEvent);
    }

    @Override
    public void deleteEmergencyEvent(UUID id) {
        emergencyEventRepository.deleteById(id);
    }
}
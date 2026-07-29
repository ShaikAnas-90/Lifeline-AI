package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.*;

import com.lifelineai.model.entity.EmergencyEvent;
import com.lifelineai.service.EmergencyEventService;

@RestController
@RequestMapping("/api/emergency-events")
public class EmergencyEventController {

    private final EmergencyEventService emergencyEventService;

    public EmergencyEventController(EmergencyEventService emergencyEventService) {
        this.emergencyEventService = emergencyEventService;
    }

    @PostMapping
    public EmergencyEvent create(@RequestBody EmergencyEvent emergencyEvent) {
        return emergencyEventService.createEmergencyEvent(emergencyEvent);
    }

    @GetMapping
    public List<EmergencyEvent> getAll() {
        return emergencyEventService.getAllEmergencyEvents();
    }

    @GetMapping("/{id}")
    public EmergencyEvent getById(@PathVariable UUID id) {
        return emergencyEventService.getEmergencyEventById(id);
    }

    @GetMapping("/user/{userId}")
    public List<EmergencyEvent> getByUser(@PathVariable UUID userId) {
        return emergencyEventService.getEventsByUser(userId);
    }

    @GetMapping("/status/{status}")
    public List<EmergencyEvent> getByStatus(@PathVariable String status) {
        return emergencyEventService.getEventsByStatus(status);
    }

    @PutMapping("/{id}")
    public EmergencyEvent update(@PathVariable UUID id,
                                 @RequestBody EmergencyEvent emergencyEvent) {
        return emergencyEventService.updateEmergencyEvent(id, emergencyEvent);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        emergencyEventService.deleteEmergencyEvent(id);
    }
}
package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lifelineai.dto.protocol.EmergencyProtocolResponse;
import com.lifelineai.mapper.EmergencyProtocolMapper;
import com.lifelineai.service.EmergencyProtocolService;

@RestController
@RequestMapping("/api/v1/protocols")
public class EmergencyProtocolController {

    private final EmergencyProtocolService emergencyProtocolService;

    public EmergencyProtocolController(EmergencyProtocolService emergencyProtocolService) {
        this.emergencyProtocolService = emergencyProtocolService;
    }

    @GetMapping
    public ResponseEntity<List<EmergencyProtocolResponse>> getAllProtocols() {

        List<EmergencyProtocolResponse> responses =
                emergencyProtocolService.getAllVerifiedProtocols()
                        .stream()
                        .map(EmergencyProtocolMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<EmergencyProtocolResponse> getProtocolById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                EmergencyProtocolMapper.toResponse(
                        emergencyProtocolService.getVerifiedProtocolById(id)));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<EmergencyProtocolResponse> getProtocolByCode(
            @PathVariable String code) {

        return ResponseEntity.ok(
                EmergencyProtocolMapper.toResponse(
                        emergencyProtocolService.findVerifiedProtocolByCode(code)));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<EmergencyProtocolResponse>> getProtocolsByCategory(
            @PathVariable UUID categoryId) {

        List<EmergencyProtocolResponse> responses =
                emergencyProtocolService.getProtocolsByCategory(categoryId)
                        .stream()
                        .map(EmergencyProtocolMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(responses);
    }
}
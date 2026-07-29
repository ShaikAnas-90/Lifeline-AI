package com.lifelineai.controller;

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

    @GetMapping("/{code}")
    public ResponseEntity<EmergencyProtocolResponse> getProtocolByCode(@PathVariable String code) {
        return ResponseEntity.ok(EmergencyProtocolMapper.toResponse(emergencyProtocolService.findVerifiedProtocolByCode(code)));
    }
}

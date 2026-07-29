package com.lifelineai.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lifelineai.exception.BusinessException;
import com.lifelineai.model.entity.EmergencyProtocol;
import com.lifelineai.repository.EmergencyProtocolRepository;
import com.lifelineai.service.EmergencyProtocolService;

@Service
@Transactional(readOnly = true)
public class EmergencyProtocolServiceImpl implements EmergencyProtocolService {

    private final EmergencyProtocolRepository emergencyProtocolRepository;

    public EmergencyProtocolServiceImpl(EmergencyProtocolRepository emergencyProtocolRepository) {
        this.emergencyProtocolRepository = emergencyProtocolRepository;
    }

    @Override
    public EmergencyProtocol findVerifiedProtocolByCode(String code) {
        EmergencyProtocol protocol = emergencyProtocolRepository.findByCode(code)
            .orElseThrow(() -> new BusinessException("Emergency protocol not found"));
        if (!Boolean.TRUE.equals(protocol.getVerified())) {
            throw new BusinessException("Emergency protocol is not verified");
        }
        return protocol;
    }
}

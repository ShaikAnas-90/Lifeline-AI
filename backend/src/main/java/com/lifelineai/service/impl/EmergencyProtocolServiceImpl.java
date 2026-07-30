package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;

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

    public EmergencyProtocolServiceImpl(
            EmergencyProtocolRepository emergencyProtocolRepository) {
        this.emergencyProtocolRepository = emergencyProtocolRepository;
    }

    @Override
    public List<EmergencyProtocol> getAllVerifiedProtocols() {

        return emergencyProtocolRepository
                .findAllByVerifiedTrueOrderBySeverityRankAsc();
    }

    @Override
    public EmergencyProtocol getVerifiedProtocolById(UUID protocolId) {

        return emergencyProtocolRepository
                .findByIdAndVerifiedTrue(protocolId)
                .orElseThrow(() ->
                        new BusinessException("Emergency protocol not found."));
    }

    @Override
    public EmergencyProtocol findVerifiedProtocolByCode(String code) {

        return emergencyProtocolRepository
                .findByCode(code)
                .filter(protocol -> Boolean.TRUE.equals(protocol.getVerified()))
                .orElseThrow(() ->
                        new BusinessException("Emergency protocol not found."));
    }

    @Override
    public List<EmergencyProtocol> getProtocolsByCategory(UUID categoryId) {

        return emergencyProtocolRepository
                .findAllByCategoryIdAndVerifiedTrueOrderBySeverityRankAsc(categoryId);
    }
}
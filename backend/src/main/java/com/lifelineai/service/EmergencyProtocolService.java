package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.model.entity.EmergencyProtocol;

public interface EmergencyProtocolService {

    /**
     * Get all verified emergency protocols.
     */
    List<EmergencyProtocol> getAllVerifiedProtocols();

    /**
     * Get a verified protocol by its ID.
     */
    EmergencyProtocol getVerifiedProtocolById(UUID protocolId);

    /**
     * Get a verified protocol by its unique code.
     */
    EmergencyProtocol findVerifiedProtocolByCode(String code);

    /**
     * Get all verified protocols belonging to a category.
     */
    List<EmergencyProtocol> getProtocolsByCategory(UUID categoryId);

}
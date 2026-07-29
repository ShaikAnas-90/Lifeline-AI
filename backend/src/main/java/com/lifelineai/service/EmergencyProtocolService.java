package com.lifelineai.service;

import com.lifelineai.model.entity.EmergencyProtocol;

public interface EmergencyProtocolService {

    EmergencyProtocol findVerifiedProtocolByCode(String code);
}

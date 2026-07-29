package com.lifelineai.service;

import java.util.UUID;

import com.lifelineai.dto.user.EmergencyContactRequest;
import com.lifelineai.dto.user.EmergencyContactResponse;
import com.lifelineai.dto.user.UserProfileResponse;
import com.lifelineai.dto.user.UserProfileUpdateRequest;

public interface UserService {

    UserProfileResponse getProfile(UUID userId);

    UserProfileResponse updateProfile(UUID userId, UserProfileUpdateRequest request);

    EmergencyContactResponse addEmergencyContact(UUID userId, EmergencyContactRequest request);

    void removeEmergencyContact(UUID userId, UUID contactId);
}

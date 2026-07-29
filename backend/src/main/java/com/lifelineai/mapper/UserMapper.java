package com.lifelineai.mapper;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.lifelineai.dto.user.EmergencyContactResponse;
import com.lifelineai.dto.user.UserProfileResponse;
import com.lifelineai.model.entity.EmergencyContact;
import com.lifelineai.model.entity.MedicalProfile;
import com.lifelineai.model.entity.User;

public final class UserMapper {

    private UserMapper() {
    }

    public static UserProfileResponse toProfileResponse(User user) {
        MedicalProfile profile = user.getMedicalProfile();
        UserProfileResponse response = new UserProfileResponse();
        response.setUserId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setBloodGroup(profile != null ? profile.getBloodGroup() : null);
        response.setAllergies(profile != null ? profile.getAllergies() : null);
        response.setMedications(profile != null ? profile.getMedications() : null);
        response.setChronicConditions(profile != null ? profile.getChronicConditions() : null);
        response.setHeightCm(profile != null ? profile.getHeightCm() : null);
        response.setWeightKg(profile != null ? profile.getWeightKg() : null);
        Integer emergencyReadinessScore = Integer.valueOf(
            profile != null && profile.getEmergencyReadinessScore() != null
                ? profile.getEmergencyReadinessScore()
                : 0
        );
        response.setEmergencyReadinessScore(emergencyReadinessScore);
        response.setEmergencyContacts(toContactResponses(user.getEmergencyContacts()));
        return response;
    }

    public static EmergencyContactResponse toContactResponse(EmergencyContact contact) {
        EmergencyContactResponse response = new EmergencyContactResponse();
        response.setId(contact.getId());
        response.setFullName(contact.getFullName());
        response.setPhoneNumber(contact.getPhoneNumber());
        response.setRelationship(contact.getRelationship());
        response.setPriorityOrder(contact.getPriorityOrder());
        response.setPrimary(contact.getPrimary());
        return response;
    }

    public static List<EmergencyContactResponse> toContactResponses(java.util.Set<EmergencyContact> contacts) {
        if (contacts == null || contacts.isEmpty()) {
            return Collections.emptyList();
        }
        return contacts.stream()
            .map(UserMapper::toContactResponse)
            .collect(Collectors.toList());
    }
}

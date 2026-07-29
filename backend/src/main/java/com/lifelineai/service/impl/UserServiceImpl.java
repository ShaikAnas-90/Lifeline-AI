package com.lifelineai.service.impl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lifelineai.dto.user.EmergencyContactRequest;
import com.lifelineai.dto.user.EmergencyContactResponse;
import com.lifelineai.dto.user.UserProfileResponse;
import com.lifelineai.dto.user.UserProfileUpdateRequest;
import com.lifelineai.exception.BusinessException;
import com.lifelineai.mapper.UserMapper;
import com.lifelineai.model.entity.EmergencyContact;
import com.lifelineai.model.entity.MedicalProfile;
import com.lifelineai.model.entity.User;
import com.lifelineai.repository.EmergencyContactRepository;
import com.lifelineai.repository.MedicalProfileRepository;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final MedicalProfileRepository medicalProfileRepository;
    private final EmergencyContactRepository emergencyContactRepository;

    public UserServiceImpl(
            UserRepository userRepository,
            MedicalProfileRepository medicalProfileRepository,
            EmergencyContactRepository emergencyContactRepository) {

        this.userRepository = userRepository;
        this.medicalProfileRepository = medicalProfileRepository;
        this.emergencyContactRepository = emergencyContactRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileResponse getProfile(UUID userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        return UserMapper.toProfileResponse(user);
    }

    @Override
    public UserProfileResponse updateProfile(UUID userId, UserProfileUpdateRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        if (request.getFullName() != null) {
            user.setFullName(request.getFullName());
        }

        if (request.getPhoneNumber() != null) {
            user.setPhoneNumber(request.getPhoneNumber());
        }

        user.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(user);

        MedicalProfile profile = medicalProfileRepository.findByUserId(userId)
                .orElseGet(() -> {
                    MedicalProfile medicalProfile = new MedicalProfile();
                    medicalProfile.setUser(user);
                    medicalProfile.setEmergencyReadinessScore(0);
                    medicalProfile.setCreatedAt(OffsetDateTime.now());
                    medicalProfile.setUpdatedAt(OffsetDateTime.now());
                    return medicalProfile;
                });

        if (request.getBloodGroup() != null) {
            profile.setBloodGroup(request.getBloodGroup());
        }

        if (request.getAllergies() != null) {
            profile.setAllergies(request.getAllergies());
        }

        if (request.getMedications() != null) {
            profile.setMedications(request.getMedications());
        }

        if (request.getChronicConditions() != null) {
            profile.setChronicConditions(request.getChronicConditions());
        }

        if (request.getHeightCm() != null) {
            profile.setHeightCm(request.getHeightCm());
        }

        if (request.getWeightKg() != null) {
            profile.setWeightKg(request.getWeightKg());
        }

        if (request.getNotes() != null) {
            profile.setNotes(request.getNotes());
        }

        profile.setUpdatedAt(OffsetDateTime.now());

        medicalProfileRepository.save(profile);

        user.setMedicalProfile(profile);

        userRepository.save(user);

        return UserMapper.toProfileResponse(user);
    }

    @Override
    public EmergencyContactResponse addEmergencyContact(
            UUID userId,
            EmergencyContactRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        if (emergencyContactRepository.existsByUserIdAndPhoneNumber(
                userId,
                request.getPhoneNumber())) {

            throw new BusinessException(
                    "Emergency contact with this phone number already exists.");
        }

        if (Boolean.TRUE.equals(request.getPrimary())) {

            List<EmergencyContact> primaryContacts =
                    emergencyContactRepository.findByUserIdAndPrimaryTrue(userId);

            for (EmergencyContact existing : primaryContacts) {
                existing.setPrimary(false);
            }

            emergencyContactRepository.saveAll(primaryContacts);
        }

        EmergencyContact contact = new EmergencyContact();

        contact.setUser(user);
        contact.setFullName(request.getFullName());
        contact.setPhoneNumber(request.getPhoneNumber());
        contact.setRelationship(request.getRelationship());
        contact.setPriorityOrder(request.getPriorityOrder());
        contact.setPrimary(Boolean.TRUE.equals(request.getPrimary()));
        contact.setCreatedAt(OffsetDateTime.now());

        EmergencyContact savedContact =
                emergencyContactRepository.save(contact);

        return UserMapper.toContactResponse(savedContact);
    }
        @Override
    public void removeEmergencyContact(UUID userId, UUID contactId) {

        EmergencyContact contact = emergencyContactRepository
                .findByIdAndUserId(contactId, userId)
                .orElseThrow(() ->
                        new BusinessException("Emergency contact not found."));

        emergencyContactRepository.delete(contact);
    }
}
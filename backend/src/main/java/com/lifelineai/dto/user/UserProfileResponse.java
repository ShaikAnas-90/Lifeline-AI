package com.lifelineai.dto.user;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class UserProfileResponse {

    private UUID userId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String bloodGroup;
    private String allergies;
    private String medications;
    private String chronicConditions;
    private BigDecimal heightCm;
    private BigDecimal weightKg;
    private Integer emergencyReadinessScore;
    private List<EmergencyContactResponse> emergencyContacts;

    public UserProfileResponse() {
    }

    public UserProfileResponse(UUID userId, String fullName, String email, String phoneNumber, String bloodGroup,
                               String allergies, String medications, String chronicConditions, BigDecimal heightCm,
                               BigDecimal weightKg, Integer emergencyReadinessScore,
                               List<EmergencyContactResponse> emergencyContacts) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bloodGroup = bloodGroup;
        this.allergies = allergies;
        this.medications = medications;
        this.chronicConditions = chronicConditions;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.emergencyReadinessScore = emergencyReadinessScore;
        this.emergencyContacts = emergencyContacts;
    }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }
    public String getMedications() { return medications; }
    public void setMedications(String medications) { this.medications = medications; }
    public String getChronicConditions() { return chronicConditions; }
    public void setChronicConditions(String chronicConditions) { this.chronicConditions = chronicConditions; }
    public BigDecimal getHeightCm() { return heightCm; }
    public void setHeightCm(BigDecimal heightCm) { this.heightCm = heightCm; }
    public BigDecimal getWeightKg() { return weightKg; }
    public void setWeightKg(BigDecimal weightKg) { this.weightKg = weightKg; }
    public Integer getEmergencyReadinessScore() { return emergencyReadinessScore; }
    public void setEmergencyReadinessScore(Integer emergencyReadinessScore) { this.emergencyReadinessScore = emergencyReadinessScore; }
    public List<EmergencyContactResponse> getEmergencyContacts() { return emergencyContacts; }
    public void setEmergencyContacts(List<EmergencyContactResponse> emergencyContacts) { this.emergencyContacts = emergencyContacts; }
}

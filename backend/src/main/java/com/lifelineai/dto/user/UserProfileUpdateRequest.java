package com.lifelineai.dto.user;

import java.math.BigDecimal;

import jakarta.validation.constraints.Size;

public class UserProfileUpdateRequest {

    @Size(max = 150)
    private String fullName;

    @Size(max = 30)
    private String phoneNumber;

    @Size(max = 10)
    private String bloodGroup;

    private String allergies;
    private String medications;
    private String chronicConditions;
    private BigDecimal heightCm;
    private BigDecimal weightKg;
    private String notes;

    public UserProfileUpdateRequest() {
    }

    public UserProfileUpdateRequest(String fullName, String phoneNumber, String bloodGroup, String allergies,
                                    String medications, String chronicConditions, BigDecimal heightCm,
                                    BigDecimal weightKg, String notes) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.bloodGroup = bloodGroup;
        this.allergies = allergies;
        this.medications = medications;
        this.chronicConditions = chronicConditions;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.notes = notes;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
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
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}

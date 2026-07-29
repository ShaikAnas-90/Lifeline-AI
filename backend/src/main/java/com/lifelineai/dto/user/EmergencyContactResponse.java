package com.lifelineai.dto.user;

import java.util.UUID;

public class EmergencyContactResponse {

    private UUID id;
    private String fullName;
    private String phoneNumber;
    private String relationship;
    private Integer priorityOrder;
    private Boolean primary;

    public EmergencyContactResponse() {
    }

    public EmergencyContactResponse(UUID id, String fullName, String phoneNumber, String relationship,
                                    Integer priorityOrder, Boolean primary) {
        this.id = id;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.relationship = relationship;
        this.priorityOrder = priorityOrder;
        this.primary = primary;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getRelationship() { return relationship; }
    public void setRelationship(String relationship) { this.relationship = relationship; }
    public Integer getPriorityOrder() { return priorityOrder; }
    public void setPriorityOrder(Integer priorityOrder) { this.priorityOrder = priorityOrder; }
    public Boolean getPrimary() { return primary; }
    public void setPrimary(Boolean primary) { this.primary = primary; }
}

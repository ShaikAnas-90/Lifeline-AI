package com.lifelineai.model.entity;

import java.time.OffsetDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "emergency_protocols")
public class EmergencyProtocol {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private EmergencyCategory category;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(name = "protocol_version", nullable = false, length = 20)
    private String protocolVersion;

    @Column(name = "severity_rank", nullable = false)
    private Integer severityRank;

    @Column(name = "triage_summary", nullable = false, columnDefinition = "TEXT")
    private String triageSummary;

    @Column(name = "response_instructions", nullable = false, columnDefinition = "TEXT")
    private String responseInstructions;

    @Column(name = "doctor_recommendation_threshold", nullable = false)
    private Integer doctorRecommendationThreshold;

    @Column(name = "is_verified", nullable = false)
    private Boolean verified;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    public EmergencyProtocol() {
    }

    public EmergencyProtocol(
            UUID id,
            EmergencyCategory category,
            String code,
            String title,
            String protocolVersion,
            Integer severityRank,
            String triageSummary,
            String responseInstructions,
            Integer doctorRecommendationThreshold,
            Boolean verified,
            OffsetDateTime createdAt,
            OffsetDateTime updatedAt) {

        this.id = id;
        this.category = category;
        this.code = code;
        this.title = title;
        this.protocolVersion = protocolVersion;
        this.severityRank = severityRank;
        this.triageSummary = triageSummary;
        this.responseInstructions = responseInstructions;
        this.doctorRecommendationThreshold = doctorRecommendationThreshold;
        this.verified = verified;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public EmergencyCategory getCategory() {
        return category;
    }

    public void setCategory(EmergencyCategory category) {
        this.category = category;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getProtocolVersion() {
        return protocolVersion;
    }

    public void setProtocolVersion(String protocolVersion) {
        this.protocolVersion = protocolVersion;
    }

    public Integer getSeverityRank() {
        return severityRank;
    }

    public void setSeverityRank(Integer severityRank) {
        this.severityRank = severityRank;
    }

    public String getTriageSummary() {
        return triageSummary;
    }

    public void setTriageSummary(String triageSummary) {
        this.triageSummary = triageSummary;
    }

    public String getResponseInstructions() {
        return responseInstructions;
    }

    public void setResponseInstructions(String responseInstructions) {
        this.responseInstructions = responseInstructions;
    }

    public Integer getDoctorRecommendationThreshold() {
        return doctorRecommendationThreshold;
    }

    public void setDoctorRecommendationThreshold(Integer doctorRecommendationThreshold) {
        this.doctorRecommendationThreshold = doctorRecommendationThreshold;
    }

    public Boolean getVerified() {
        return verified;
    }

    public void setVerified(Boolean verified) {
        this.verified = verified;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
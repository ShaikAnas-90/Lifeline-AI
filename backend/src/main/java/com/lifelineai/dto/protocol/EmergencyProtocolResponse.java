package com.lifelineai.dto.protocol;

import java.util.UUID;


public class EmergencyProtocolResponse {

    private UUID id;
    private String code;
    private String title;
    private String protocolVersion;
    private Integer severityRank;
    private String triageSummary;
    private String responseInstructions;
    private Integer doctorRecommendationThreshold;
    private Boolean verified;

    public EmergencyProtocolResponse() {
    }

    public EmergencyProtocolResponse(UUID id, String code, String title, String protocolVersion,
                                     Integer severityRank, String triageSummary, String responseInstructions,
                                     Integer doctorRecommendationThreshold, Boolean verified) {
        this.id = id;
        this.code = code;
        this.title = title;
        this.protocolVersion = protocolVersion;
        this.severityRank = severityRank;
        this.triageSummary = triageSummary;
        this.responseInstructions = responseInstructions;
        this.doctorRecommendationThreshold = doctorRecommendationThreshold;
        this.verified = verified;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getProtocolVersion() { return protocolVersion; }
    public void setProtocolVersion(String protocolVersion) { this.protocolVersion = protocolVersion; }
    public Integer getSeverityRank() { return severityRank; }
    public void setSeverityRank(Integer severityRank) { this.severityRank = severityRank; }
    public String getTriageSummary() { return triageSummary; }
    public void setTriageSummary(String triageSummary) { this.triageSummary = triageSummary; }
    public String getResponseInstructions() { return responseInstructions; }
    public void setResponseInstructions(String responseInstructions) { this.responseInstructions = responseInstructions; }
    public Integer getDoctorRecommendationThreshold() { return doctorRecommendationThreshold; }
    public void setDoctorRecommendationThreshold(Integer doctorRecommendationThreshold) { this.doctorRecommendationThreshold = doctorRecommendationThreshold; }
    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }
}

package com.lifelineai.dto.request.search;

import java.util.UUID;

import com.lifelineai.common.dto.PageRequestDto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "Doctor Search Request",
        description = "Search filters for retrieving doctors."
)
public class DoctorSearchRequest extends PageRequestDto {

    @Schema(
            description = "Doctor specialization",
            example = "Cardiology"
    )
    private String specialization;

    @Schema(
            description = "Hospital UUID",
            example = "550e8400-e29b-41d4-a716-446655440000"
    )
    private UUID hospitalId;

    @Schema(
            description = "Doctor availability status",
            example = "true"
    )
    private Boolean available;

    @Schema(
            description = "Search keyword for doctor's name, email, phone number or specialization",
            example = "kumar"
    )
    private String search;

    public DoctorSearchRequest() {
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public UUID getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(UUID hospitalId) {
        this.hospitalId = hospitalId;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public String getSearch() {
        return search;
    }

    public void setSearch(String search) {
        this.search = search;
    }
}
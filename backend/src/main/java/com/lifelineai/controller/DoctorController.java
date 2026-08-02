package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.DoctorRequest;
import com.lifelineai.dto.response.DoctorResponse;
import com.lifelineai.service.DoctorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/doctors")
@Tag(
        name = "Doctors",
        description = "APIs for managing doctors, their profiles, hospital assignments, and specializations."
)
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @Operation(
            summary = "Create Doctor",
            description = "Creates a new doctor profile and assigns the doctor to a hospital."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Doctor created successfully",
                    content = @Content(schema = @Schema(implementation = DoctorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid doctor information"
            )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DoctorResponse createDoctor(
            @Valid
            @RequestBody
            @Parameter(description = "Doctor information", required = true)
            DoctorRequest request) {

        return doctorService.createDoctor(request);
    }

    @Operation(
            summary = "Get All Doctors",
            description = "Returns a list of all registered doctors."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Doctors retrieved successfully"
            )
    })
    @GetMapping
    public List<DoctorResponse> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @Operation(
            summary = "Search Doctors",
            description = "Search, filter, sort and paginate doctors."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Doctors retrieved successfully"
            )
    })
    @GetMapping("/search")
    public Page<DoctorResponse> searchDoctors(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "fullName")
            String sortBy,

            @RequestParam(defaultValue = "ASC")
            String direction,

            @RequestParam(required = false)
            String specialization,

            @RequestParam(required = false)
            UUID hospitalId,

            @RequestParam(required = false)
            Boolean available,

            @RequestParam(required = false)
            String search) {

        return doctorService.searchDoctors(
                page,
                size,
                sortBy,
                direction,
                specialization,
                hospitalId,
                available,
                search);
    }

    @Operation(
            summary = "Get Doctor By ID",
            description = "Retrieves a doctor's complete profile using the doctor ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Doctor found",
                    content = @Content(schema = @Schema(implementation = DoctorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Doctor not found"
            )
    })
    @GetMapping("/{doctorId}")
    public DoctorResponse getDoctorById(
            @Parameter(description = "Doctor UUID", required = true)
            @PathVariable UUID doctorId) {

        return doctorService.getDoctorById(doctorId);
    }

    @Operation(
            summary = "Get Doctors By Hospital",
            description = "Returns all doctors working in the specified hospital."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Doctors retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Hospital not found"
            )
    })
    @GetMapping("/hospital/{hospitalId}")
    public List<DoctorResponse> getDoctorsByHospital(
            @Parameter(description = "Hospital UUID", required = true)
            @PathVariable UUID hospitalId) {

        return doctorService.getDoctorsByHospital(hospitalId);
    }

    @Operation(
            summary = "Get Doctors By Specialization",
            description = "Returns all doctors having the specified medical specialization."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Doctors retrieved successfully"
            )
    })
    @GetMapping("/specialization/{specialization}")
    public List<DoctorResponse> getDoctorsBySpecialization(
            @Parameter(
                    description = "Doctor specialization (Cardiology, Neurology, Orthopedics, etc.)",
                    required = true)
            @PathVariable String specialization) {

        return doctorService.getDoctorsBySpecialization(specialization);
    }

    @Operation(
            summary = "Update Doctor",
            description = "Updates an existing doctor's profile."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Doctor updated successfully",
                    content = @Content(schema = @Schema(implementation = DoctorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Doctor not found"
            )
    })
    @PutMapping("/{doctorId}")
    public DoctorResponse updateDoctor(

            @Parameter(description = "Doctor UUID", required = true)
            @PathVariable UUID doctorId,

            @Valid
            @RequestBody
            @Parameter(description = "Updated doctor information", required = true)
            DoctorRequest request) {

        return doctorService.updateDoctor(doctorId, request);
    }

    @Operation(
            summary = "Delete Doctor",
            description = "Deletes a doctor from the system."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Doctor deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Doctor not found"
            )
    })
    @DeleteMapping("/{doctorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDoctor(

            @Parameter(description = "Doctor UUID", required = true)
            @PathVariable UUID doctorId) {

        doctorService.deleteDoctor(doctorId);
    }
}
package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.PrescriptionRequest;
import com.lifelineai.dto.response.PrescriptionResponse;
import com.lifelineai.service.PrescriptionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin(origins = "*")
@Tag(
        name = "Prescriptions",
        description = "APIs for creating, managing, retrieving, updating, and deleting patient prescriptions."
)
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @Operation(
            summary = "Create Prescription",
            description = "Creates a new prescription for a patient by a doctor."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Prescription created successfully",
                    content = @Content(schema = @Schema(implementation = PrescriptionResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid prescription details"
            )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrescriptionResponse createPrescription(

            @Valid
            @RequestBody
            @Parameter(description = "Prescription details", required = true)
            PrescriptionRequest request) {

        return prescriptionService.createPrescription(request);
    }

    @Operation(
            summary = "Get All Prescriptions",
            description = "Returns all prescriptions available in the system."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Prescriptions retrieved successfully"
            )
    })
    @GetMapping
    public List<PrescriptionResponse> getAllPrescriptions() {

        return prescriptionService.getAllPrescriptions();
    }

    @Operation(
            summary = "Get Prescription By ID",
            description = "Retrieves a prescription using its unique identifier."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Prescription found",
                    content = @Content(schema = @Schema(implementation = PrescriptionResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Prescription not found"
            )
    })
    @GetMapping("/{prescriptionId}")
    public PrescriptionResponse getPrescriptionById(

            @Parameter(description = "Prescription UUID", required = true)
            @PathVariable UUID prescriptionId) {

        return prescriptionService.getPrescriptionById(prescriptionId);
    }

    @Operation(
            summary = "Get User Prescriptions",
            description = "Returns all prescriptions belonging to a specific user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Prescriptions retrieved successfully"
            )
    })
    @GetMapping("/user/{userId}")
    public List<PrescriptionResponse> getPrescriptionsByUser(

            @Parameter(description = "User UUID", required = true)
            @PathVariable UUID userId) {

        return prescriptionService.getPrescriptionsByUser(userId);
    }

    @Operation(
            summary = "Get Doctor Prescriptions",
            description = "Returns all prescriptions issued by a specific doctor."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Prescriptions retrieved successfully"
            )
    })
    @GetMapping("/doctor/{doctorId}")
    public List<PrescriptionResponse> getPrescriptionsByDoctor(

            @Parameter(description = "Doctor UUID", required = true)
            @PathVariable UUID doctorId) {

        return prescriptionService.getPrescriptionsByDoctor(doctorId);
    }

    @Operation(
            summary = "Update Prescription",
            description = "Updates an existing prescription."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Prescription updated successfully",
                    content = @Content(schema = @Schema(implementation = PrescriptionResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Prescription not found"
            )
    })
    @PutMapping("/{prescriptionId}")
    public PrescriptionResponse updatePrescription(

            @Parameter(description = "Prescription UUID", required = true)
            @PathVariable UUID prescriptionId,

            @Valid
            @RequestBody
            @Parameter(description = "Updated prescription information", required = true)
            PrescriptionRequest request) {

        return prescriptionService.updatePrescription(
                prescriptionId,
                request);
    }

    @Operation(
            summary = "Delete Prescription",
            description = "Permanently removes a prescription from the system."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Prescription deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Prescription not found"
            )
    })
    @DeleteMapping("/{prescriptionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePrescription(

            @Parameter(description = "Prescription UUID", required = true)
            @PathVariable UUID prescriptionId) {

        prescriptionService.deletePrescription(prescriptionId);
    }
}
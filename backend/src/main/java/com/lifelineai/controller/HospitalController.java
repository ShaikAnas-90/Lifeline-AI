package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.hospital.HospitalRequest;
import com.lifelineai.dto.hospital.HospitalResponse;
import com.lifelineai.service.HospitalService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/hospitals")
@Validated
@Tag(
        name = "Hospitals",
        description = "APIs for managing hospitals, retrieving hospital details, and searching hospitals by city."
)
public class HospitalController {

    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @Operation(
            summary = "Create Hospital",
            description = "Creates a new hospital and stores it in the system."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Hospital created successfully",
                    content = @Content(schema = @Schema(implementation = HospitalResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid hospital details"
            )
    })
    @PostMapping
    public ResponseEntity<HospitalResponse> createHospital(

            @Valid
            @RequestBody
            @Parameter(description = "Hospital information", required = true)
            HospitalRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(hospitalService.createHospital(request));
    }

    @Operation(
            summary = "Get All Hospitals",
            description = "Returns a list of all registered hospitals."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Hospitals retrieved successfully"
            )
    })
    @GetMapping
    public ResponseEntity<List<HospitalResponse>> getAllHospitals() {

        return ResponseEntity.ok(
                hospitalService.getAllHospitals());
    }

    @Operation(
            summary = "Get Hospital By ID",
            description = "Retrieves complete information of a hospital using its unique ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Hospital found",
                    content = @Content(schema = @Schema(implementation = HospitalResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Hospital not found"
            )
    })
    @GetMapping("/{hospitalId}")
    public ResponseEntity<HospitalResponse> getHospitalById(

            @Parameter(description = "Hospital UUID", required = true)
            @PathVariable UUID hospitalId) {

        return ResponseEntity.ok(
                hospitalService.getHospitalById(hospitalId));
    }

    @Operation(
            summary = "Get Hospitals By City",
            description = "Returns all hospitals available in the specified city."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Hospitals retrieved successfully"
            )
    })
    @GetMapping("/city/{city}")
    public ResponseEntity<List<HospitalResponse>> getHospitalsByCity(

            @Parameter(
                    description = "City name (e.g. Hyderabad, Mumbai, Delhi)",
                    required = true)
            @PathVariable String city) {

        return ResponseEntity.ok(
                hospitalService.getHospitalsByCity(city));
    }
}
package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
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
        description = "APIs for managing hospitals, retrieving hospital details, and searching hospitals."
)
public class HospitalController {

    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @Operation(
            summary = "Create Hospital",
            description = "Creates a new hospital."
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
            description = "Returns all hospitals."
    )
    @GetMapping
    public ResponseEntity<List<HospitalResponse>> getAllHospitals() {

        return ResponseEntity.ok(
                hospitalService.getAllHospitals());
    }

    @Operation(
            summary = "Search Hospitals",
            description = "Search, filter, sort and paginate hospitals."
    )
    @GetMapping("/search")
    public ResponseEntity<Page<HospitalResponse>> searchHospitals(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "name")
            String sortBy,

            @RequestParam(defaultValue = "ASC")
            String direction,

            @RequestParam(required = false)
            String city,

            @RequestParam(required = false)
            Boolean emergencyAvailable,

            @RequestParam(required = false)
            Boolean open24Hours,

            @RequestParam(required = false)
            String search) {

        return ResponseEntity.ok(
                hospitalService.searchHospitals(
                        page,
                        size,
                        sortBy,
                        direction,
                        city,
                        emergencyAvailable,
                        open24Hours,
                        search));
    }

    @Operation(
            summary = "Get Hospital By ID",
            description = "Returns hospital details by ID."
    )
    @GetMapping("/{hospitalId}")
    public ResponseEntity<HospitalResponse> getHospitalById(
            @PathVariable UUID hospitalId) {

        return ResponseEntity.ok(
                hospitalService.getHospitalById(hospitalId));
    }

    @Operation(
            summary = "Get Hospitals By City",
            description = "Returns hospitals available in a city."
    )
    @GetMapping("/city/{city}")
    public ResponseEntity<List<HospitalResponse>> getHospitalsByCity(
            @PathVariable String city) {

        return ResponseEntity.ok(
                hospitalService.getHospitalsByCity(city));
    }

    @Operation(
            summary = "Update Hospital",
            description = "Updates an existing hospital."
    )
    @PutMapping("/{hospitalId}")
    public ResponseEntity<HospitalResponse> updateHospital(

            @PathVariable UUID hospitalId,

            @Valid
            @RequestBody
            HospitalRequest request) {

        return ResponseEntity.ok(
                hospitalService.updateHospital(
                        hospitalId,
                        request));
    }

    @Operation(
            summary = "Delete Hospital",
            description = "Deletes a hospital."
    )
    @DeleteMapping("/{hospitalId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteHospital(
            @PathVariable UUID hospitalId) {

        hospitalService.deleteHospital(hospitalId);
    }
}
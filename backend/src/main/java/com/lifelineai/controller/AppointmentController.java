package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.AppointmentRequest;
import com.lifelineai.dto.response.AppointmentResponse;
import com.lifelineai.service.AppointmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
@Tag(
        name = "Appointments",
        description = "APIs for booking, managing, confirming, completing, and cancelling doctor appointments."
)
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @Operation(
            summary = "Create Appointment",
            description = "Books a new appointment between a patient and a doctor."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Appointment created successfully",
                    content = @Content(schema = @Schema(implementation = AppointmentResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid appointment details"
            )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentResponse createAppointment(

            @Valid
            @RequestBody
            @Parameter(description = "Appointment details", required = true)
            AppointmentRequest request) {

        return appointmentService.createAppointment(request);
    }

    @Operation(
            summary = "Get All Appointments",
            description = "Returns a list of all appointments in the system."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Appointments retrieved successfully"
            )
    })
    @GetMapping
    public List<AppointmentResponse> getAllAppointments() {

        return appointmentService.getAllAppointments();
    }

    @Operation(
            summary = "Get Appointment By ID",
            description = "Retrieves a specific appointment using its unique ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Appointment found",
                    content = @Content(schema = @Schema(implementation = AppointmentResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Appointment not found"
            )
    })
    @GetMapping("/{appointmentId}")
    public AppointmentResponse getAppointmentById(

            @Parameter(description = "Appointment UUID", required = true)
            @PathVariable UUID appointmentId) {

        return appointmentService.getAppointmentById(appointmentId);
    }

    @Operation(
            summary = "Get User Appointments",
            description = "Returns all appointments booked by a specific user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Appointments retrieved successfully"
            )
    })
    @GetMapping("/user/{userId}")
    public List<AppointmentResponse> getAppointmentsByUser(

            @Parameter(description = "User UUID", required = true)
            @PathVariable UUID userId) {

        return appointmentService.getAppointmentsByUser(userId);
    }

    @Operation(
            summary = "Get Doctor Appointments",
            description = "Returns all appointments assigned to a specific doctor."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Appointments retrieved successfully"
            )
    })
    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentResponse> getAppointmentsByDoctor(

            @Parameter(description = "Doctor UUID", required = true)
            @PathVariable UUID doctorId) {

        return appointmentService.getAppointmentsByDoctor(doctorId);
    }

    @Operation(
            summary = "Update Appointment",
            description = "Updates appointment details such as date, time or status."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Appointment updated successfully",
                    content = @Content(schema = @Schema(implementation = AppointmentResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Appointment not found"
            )
    })
    @PutMapping("/{appointmentId}")
    public AppointmentResponse updateAppointment(

            @Parameter(description = "Appointment UUID", required = true)
            @PathVariable UUID appointmentId,

            @Valid
            @RequestBody
            @Parameter(description = "Updated appointment information", required = true)
            AppointmentRequest request) {

        return appointmentService.updateAppointment(appointmentId, request);
    }

    @Operation(
            summary = "Confirm Appointment",
            description = "Marks a booked appointment as confirmed."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Appointment confirmed successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Appointment not found"
            )
    })
    @PatchMapping("/{appointmentId}/confirm")
    public AppointmentResponse confirmAppointment(

            @Parameter(description = "Appointment UUID", required = true)
            @PathVariable UUID appointmentId) {

        return appointmentService.confirmAppointment(appointmentId);
    }

    @Operation(
            summary = "Complete Appointment",
            description = "Marks an appointment as completed after consultation."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Appointment completed successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Appointment not found"
            )
    })
    @PatchMapping("/{appointmentId}/complete")
    public AppointmentResponse completeAppointment(

            @Parameter(description = "Appointment UUID", required = true)
            @PathVariable UUID appointmentId) {

        return appointmentService.completeAppointment(appointmentId);
    }

    @Operation(
            summary = "Cancel Appointment",
            description = "Cancels an existing appointment."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Appointment cancelled successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Appointment not found"
            )
    })
    @PatchMapping("/{appointmentId}/cancel")
    public AppointmentResponse cancelAppointment(

            @Parameter(description = "Appointment UUID", required = true)
            @PathVariable UUID appointmentId) {

        return appointmentService.cancelAppointment(appointmentId);
    }

    @Operation(
            summary = "Delete Appointment",
            description = "Permanently deletes an appointment from the system."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Appointment deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Appointment not found"
            )
    })
    @DeleteMapping("/{appointmentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAppointment(

            @Parameter(description = "Appointment UUID", required = true)
            @PathVariable UUID appointmentId) {

        appointmentService.deleteAppointment(appointmentId);
    }
}
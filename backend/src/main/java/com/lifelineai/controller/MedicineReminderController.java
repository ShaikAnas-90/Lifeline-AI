package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.MedicineReminderRequest;
import com.lifelineai.dto.response.MedicineReminderResponse;
import com.lifelineai.service.MedicineReminderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/medicine-reminders")
@CrossOrigin(origins = "*")
@Tag(
        name = "Medicine Reminders",
        description = "APIs for creating, managing, updating, tracking, and deleting medicine reminders."
)
public class MedicineReminderController {

    private final MedicineReminderService medicineReminderService;

    public MedicineReminderController(MedicineReminderService medicineReminderService) {
        this.medicineReminderService = medicineReminderService;
    }

    @Operation(
            summary = "Create Medicine Reminder",
            description = "Creates a new medicine reminder for a user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Medicine reminder created successfully",
                    content = @Content(schema = @Schema(implementation = MedicineReminderResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid reminder details"
            )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MedicineReminderResponse createReminder(

            @Valid
            @RequestBody
            @Parameter(description = "Medicine reminder information", required = true)
            MedicineReminderRequest request) {

        return medicineReminderService.createReminder(request);
    }

    @Operation(
            summary = "Get All Medicine Reminders",
            description = "Returns all medicine reminders available in the system."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Medicine reminders retrieved successfully"
            )
    })
    @GetMapping
    public List<MedicineReminderResponse> getAllReminders() {

        return medicineReminderService.getAllReminders();
    }

    @Operation(
            summary = "Get Medicine Reminder By ID",
            description = "Retrieves a medicine reminder using its unique ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Medicine reminder found",
                    content = @Content(schema = @Schema(implementation = MedicineReminderResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Medicine reminder not found"
            )
    })
    @GetMapping("/{reminderId}")
    public MedicineReminderResponse getReminderById(

            @Parameter(description = "Medicine Reminder UUID", required = true)
            @PathVariable UUID reminderId) {

        return medicineReminderService.getReminderById(reminderId);
    }

    @Operation(
            summary = "Get User Medicine Reminders",
            description = "Returns all medicine reminders belonging to a specific user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Medicine reminders retrieved successfully"
            )
    })
    @GetMapping("/user/{userId}")
    public List<MedicineReminderResponse> getRemindersByUser(

            @Parameter(description = "User UUID", required = true)
            @PathVariable UUID userId) {

        return medicineReminderService.getRemindersByUser(userId);
    }

    @Operation(
            summary = "Update Medicine Reminder",
            description = "Updates an existing medicine reminder."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Medicine reminder updated successfully",
                    content = @Content(schema = @Schema(implementation = MedicineReminderResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Medicine reminder not found"
            )
    })
    @PutMapping("/{reminderId}")
    public MedicineReminderResponse updateReminder(

            @Parameter(description = "Medicine Reminder UUID", required = true)
            @PathVariable UUID reminderId,

            @Valid
            @RequestBody
            @Parameter(description = "Updated medicine reminder information", required = true)
            MedicineReminderRequest request) {

        return medicineReminderService.updateReminder(reminderId, request);
    }

    @Operation(
            summary = "Mark Medicine As Taken",
            description = "Marks a scheduled medicine reminder as completed after the medicine has been taken."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Medicine marked as taken successfully",
                    content = @Content(schema = @Schema(implementation = MedicineReminderResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Medicine reminder not found"
            )
    })
    @PatchMapping("/{reminderId}/taken")
    public MedicineReminderResponse markAsTaken(

            @Parameter(description = "Medicine Reminder UUID", required = true)
            @PathVariable UUID reminderId) {

        return medicineReminderService.markAsTaken(reminderId);
    }

    @Operation(
            summary = "Delete Medicine Reminder",
            description = "Deletes a medicine reminder permanently."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Medicine reminder deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Medicine reminder not found"
            )
    })
    @DeleteMapping("/{reminderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReminder(

            @Parameter(description = "Medicine Reminder UUID", required = true)
            @PathVariable UUID reminderId) {

        medicineReminderService.deleteReminder(reminderId);
    }
}
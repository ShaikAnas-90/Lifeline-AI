package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.NotificationRequest;
import com.lifelineai.dto.response.NotificationResponse;
import com.lifelineai.service.NotificationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
@Tag(
        name = "Notifications",
        description = "APIs for creating, managing, retrieving, updating, reading, and deleting user notifications."
)
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Operation(
            summary = "Create Notification",
            description = "Creates a new notification for a user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Notification created successfully",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid notification details"
            )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationResponse createNotification(

            @Valid
            @RequestBody
            @Parameter(description = "Notification information", required = true)
            NotificationRequest request) {

        return notificationService.createNotification(request);
    }

    @Operation(
            summary = "Get All Notifications",
            description = "Returns all notifications available in the system."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Notifications retrieved successfully"
            )
    })
    @GetMapping
    public List<NotificationResponse> getAllNotifications() {

        return notificationService.getAllNotifications();
    }

    @Operation(
            summary = "Get Notification By ID",
            description = "Retrieves a notification using its unique identifier."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Notification found",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Notification not found"
            )
    })
    @GetMapping("/{notificationId}")
    public NotificationResponse getNotificationById(

            @Parameter(description = "Notification UUID", required = true)
            @PathVariable UUID notificationId) {

        return notificationService.getNotificationById(notificationId);
    }

    @Operation(
            summary = "Get User Notifications",
            description = "Returns all notifications belonging to a specific user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Notifications retrieved successfully"
            )
    })
    @GetMapping("/user/{userId}")
    public List<NotificationResponse> getNotificationsByUser(

            @Parameter(description = "User UUID", required = true)
            @PathVariable UUID userId) {

        return notificationService.getNotificationsByUser(userId);
    }

    @Operation(
            summary = "Update Notification",
            description = "Updates an existing notification."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Notification updated successfully",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Notification not found"
            )
    })
    @PutMapping("/{notificationId}")
    public NotificationResponse updateNotification(

            @Parameter(description = "Notification UUID", required = true)
            @PathVariable UUID notificationId,

            @Valid
            @RequestBody
            @Parameter(description = "Updated notification information", required = true)
            NotificationRequest request) {

        return notificationService.updateNotification(notificationId, request);
    }

    @Operation(
            summary = "Mark Notification As Read",
            description = "Marks a notification as read by the user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Notification marked as read successfully",
                    content = @Content(schema = @Schema(implementation = NotificationResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Notification not found"
            )
    })
    @PatchMapping("/{notificationId}/read")
    public NotificationResponse markAsRead(

            @Parameter(description = "Notification UUID", required = true)
            @PathVariable UUID notificationId) {

        return notificationService.markAsRead(notificationId);
    }

    @Operation(
            summary = "Delete Notification",
            description = "Permanently deletes a notification."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Notification deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Notification not found"
            )
    })
    @DeleteMapping("/{notificationId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNotification(

            @Parameter(description = "Notification UUID", required = true)
            @PathVariable UUID notificationId) {

        notificationService.deleteNotification(notificationId);
    }
}
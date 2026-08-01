package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.NotificationRequest;
import com.lifelineai.dto.response.NotificationResponse;
import com.lifelineai.service.NotificationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationResponse createNotification(
            @Valid @RequestBody NotificationRequest request) {

        return notificationService.createNotification(request);
    }

    @GetMapping
    public List<NotificationResponse> getAllNotifications() {

        return notificationService.getAllNotifications();
    }

    @GetMapping("/{notificationId}")
    public NotificationResponse getNotificationById(
            @PathVariable UUID notificationId) {

        return notificationService.getNotificationById(notificationId);
    }

    @GetMapping("/user/{userId}")
    public List<NotificationResponse> getNotificationsByUser(
            @PathVariable UUID userId) {

        return notificationService.getNotificationsByUser(userId);
    }

    @PutMapping("/{notificationId}")
    public NotificationResponse updateNotification(
            @PathVariable UUID notificationId,
            @Valid @RequestBody NotificationRequest request) {

        return notificationService.updateNotification(notificationId, request);
    }

    @PatchMapping("/{notificationId}/read")
    public NotificationResponse markAsRead(
            @PathVariable UUID notificationId) {

        return notificationService.markAsRead(notificationId);
    }

    @DeleteMapping("/{notificationId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNotification(
            @PathVariable UUID notificationId) {

        notificationService.deleteNotification(notificationId);
    }
}
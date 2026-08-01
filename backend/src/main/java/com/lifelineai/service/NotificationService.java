package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.dto.request.NotificationRequest;
import com.lifelineai.dto.response.NotificationResponse;

public interface NotificationService {

    NotificationResponse createNotification(NotificationRequest request);

    List<NotificationResponse> getAllNotifications();

    NotificationResponse getNotificationById(UUID notificationId);

    List<NotificationResponse> getNotificationsByUser(UUID userId);

    NotificationResponse updateNotification(UUID notificationId,
                                            NotificationRequest request);

    NotificationResponse markAsRead(UUID notificationId);

    void deleteNotification(UUID notificationId);
}
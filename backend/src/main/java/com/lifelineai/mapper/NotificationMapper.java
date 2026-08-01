package com.lifelineai.mapper;

import org.springframework.stereotype.Component;

import com.lifelineai.dto.request.NotificationRequest;
import com.lifelineai.dto.response.NotificationResponse;
import com.lifelineai.model.entity.Notification;
import com.lifelineai.model.entity.User;

@Component
public class NotificationMapper {

    public Notification toEntity(NotificationRequest request, User user) {

        Notification notification = new Notification();

        notification.setUser(user);
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setType(request.getType());
        notification.setIsRead(false);

        return notification;
    }

    public NotificationResponse toResponse(Notification notification) {

        NotificationResponse response = new NotificationResponse();

        response.setId(notification.getId());

        response.setUserId(
                notification.getUser().getId());

        response.setUserName(
                notification.getUser().getFullName());

        response.setTitle(
                notification.getTitle());

        response.setMessage(
                notification.getMessage());

        response.setType(
                notification.getType());

        response.setIsRead(
                notification.getIsRead());

        response.setCreatedAt(
                notification.getCreatedAt());

        return response;
    }

    public void updateEntity(Notification notification,
                             NotificationRequest request,
                             User user) {

        notification.setUser(user);
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setType(request.getType());
    }
}
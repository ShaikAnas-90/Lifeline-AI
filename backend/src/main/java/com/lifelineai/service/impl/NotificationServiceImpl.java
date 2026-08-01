package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lifelineai.dto.request.NotificationRequest;
import com.lifelineai.dto.response.NotificationResponse;
import com.lifelineai.mapper.NotificationMapper;
import com.lifelineai.model.entity.Notification;
import com.lifelineai.model.entity.User;
import com.lifelineai.repository.NotificationRepository;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.NotificationService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final NotificationMapper notificationMapper;

    public NotificationServiceImpl(
            NotificationRepository notificationRepository,
            UserRepository userRepository,
            NotificationMapper notificationMapper) {

        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
        this.notificationMapper = notificationMapper;
    }

    @Override
    public NotificationResponse createNotification(NotificationRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        Notification notification = notificationMapper.toEntity(request, user);

        notification = notificationRepository.save(notification);

        return notificationMapper.toResponse(notification);
    }

    @Override
    public List<NotificationResponse> getAllNotifications() {

        return notificationRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(notificationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public NotificationResponse getNotificationById(UUID notificationId) {

        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new EntityNotFoundException("Notification not found"));

        return notificationMapper.toResponse(notification);
    }

    @Override
    public List<NotificationResponse> getNotificationsByUser(UUID userId) {

        return notificationRepository.findAllByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(notificationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public NotificationResponse updateNotification(
            UUID notificationId,
            NotificationRequest request) {

        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new EntityNotFoundException("Notification not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        notificationMapper.updateEntity(notification, request, user);

        notification = notificationRepository.save(notification);

        return notificationMapper.toResponse(notification);
    }

    @Override
    public NotificationResponse markAsRead(UUID notificationId) {

        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new EntityNotFoundException("Notification not found"));

        notification.setIsRead(true);

        notification = notificationRepository.save(notification);

        return notificationMapper.toResponse(notification);
    }

    @Override
    public void deleteNotification(UUID notificationId) {

        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new EntityNotFoundException("Notification not found"));

        notificationRepository.delete(notification);
    }
}
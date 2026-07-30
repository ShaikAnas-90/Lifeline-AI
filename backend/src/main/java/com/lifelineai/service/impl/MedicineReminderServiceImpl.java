package com.lifelineai.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lifelineai.dto.request.MedicineReminderRequest;
import com.lifelineai.dto.response.MedicineReminderResponse;
import com.lifelineai.mapper.MedicineReminderMapper;
import com.lifelineai.model.entity.MedicineReminder;
import com.lifelineai.model.entity.User;
import com.lifelineai.model.enums.MedicineReminderStatus;
import com.lifelineai.repository.MedicineReminderRepository;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.MedicineReminderService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class MedicineReminderServiceImpl implements MedicineReminderService {

    private final MedicineReminderRepository reminderRepository;
    private final UserRepository userRepository;
    private final MedicineReminderMapper reminderMapper;

    public MedicineReminderServiceImpl(
            MedicineReminderRepository reminderRepository,
            UserRepository userRepository,
            MedicineReminderMapper reminderMapper) {

        this.reminderRepository = reminderRepository;
        this.userRepository = userRepository;
        this.reminderMapper = reminderMapper;
    }

    @Override
    public MedicineReminderResponse createReminder(MedicineReminderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        MedicineReminder reminder = reminderMapper.toEntity(request, user);

        reminder = reminderRepository.save(reminder);

        return reminderMapper.toResponse(reminder);
    }

    @Override
    public List<MedicineReminderResponse> getAllReminders() {

        return reminderRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(reminderMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MedicineReminderResponse getReminderById(UUID reminderId) {

        MedicineReminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new EntityNotFoundException("Medicine reminder not found"));

        return reminderMapper.toResponse(reminder);
    }

    @Override
    public List<MedicineReminderResponse> getRemindersByUser(UUID userId) {

        return reminderRepository.findAllByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(reminderMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MedicineReminderResponse updateReminder(UUID reminderId,
                                                   MedicineReminderRequest request) {

        MedicineReminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new EntityNotFoundException("Medicine reminder not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        reminderMapper.updateEntity(reminder, request, user);

        reminder = reminderRepository.save(reminder);

        return reminderMapper.toResponse(reminder);
    }

    @Override
    public MedicineReminderResponse markAsTaken(UUID reminderId) {

        MedicineReminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new EntityNotFoundException("Medicine reminder not found"));

        reminder.setStatus(MedicineReminderStatus.TAKEN);

        reminder = reminderRepository.save(reminder);

        return reminderMapper.toResponse(reminder);
    }

    @Override
    public void deleteReminder(UUID reminderId) {

        MedicineReminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new EntityNotFoundException("Medicine reminder not found"));

        reminderRepository.delete(reminder);
    }
}
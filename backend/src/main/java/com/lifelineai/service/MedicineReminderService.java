package com.lifelineai.service;

import java.util.List;
import java.util.UUID;

import com.lifelineai.dto.request.MedicineReminderRequest;
import com.lifelineai.dto.response.MedicineReminderResponse;

public interface MedicineReminderService {

    MedicineReminderResponse createReminder(MedicineReminderRequest request);

    List<MedicineReminderResponse> getAllReminders();

    MedicineReminderResponse getReminderById(UUID reminderId);

    List<MedicineReminderResponse> getRemindersByUser(UUID userId);

    MedicineReminderResponse updateReminder(UUID reminderId,
                                            MedicineReminderRequest request);

    MedicineReminderResponse markAsTaken(UUID reminderId);

    void deleteReminder(UUID reminderId);
}
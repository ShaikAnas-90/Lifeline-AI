package com.lifelineai.mapper;

import org.springframework.stereotype.Component;

import com.lifelineai.dto.request.MedicineReminderRequest;
import com.lifelineai.dto.response.MedicineReminderResponse;
import com.lifelineai.model.entity.MedicineReminder;
import com.lifelineai.model.entity.User;

@Component
public class MedicineReminderMapper {

    public MedicineReminder toEntity(MedicineReminderRequest request,
                                     User user) {

        MedicineReminder reminder = new MedicineReminder();

        reminder.setUser(user);
        reminder.setMedicineName(request.getMedicineName());
        reminder.setDosage(request.getDosage());
        reminder.setFrequency(request.getFrequency());
        reminder.setStartDate(request.getStartDate());
        reminder.setEndDate(request.getEndDate());
        reminder.setReminderTime(request.getReminderTime());

        return reminder;
    }

    public MedicineReminderResponse toResponse(MedicineReminder reminder) {

        MedicineReminderResponse response = new MedicineReminderResponse();

        response.setId(reminder.getId());

        response.setUserId(
                reminder.getUser().getId());

        response.setUserName(
                reminder.getUser().getFullName());

        response.setMedicineName(
                reminder.getMedicineName());

        response.setDosage(
                reminder.getDosage());

        response.setFrequency(
                reminder.getFrequency());

        response.setStartDate(
                reminder.getStartDate());

        response.setEndDate(
                reminder.getEndDate());

        response.setReminderTime(
                reminder.getReminderTime());

        response.setStatus(
                reminder.getStatus());

        response.setCreatedAt(
                reminder.getCreatedAt());

        return response;
    }

    public void updateEntity(MedicineReminder reminder,
                             MedicineReminderRequest request,
                             User user) {

        reminder.setUser(user);
        reminder.setMedicineName(request.getMedicineName());
        reminder.setDosage(request.getDosage());
        reminder.setFrequency(request.getFrequency());
        reminder.setStartDate(request.getStartDate());
        reminder.setEndDate(request.getEndDate());
        reminder.setReminderTime(request.getReminderTime());
    }
}
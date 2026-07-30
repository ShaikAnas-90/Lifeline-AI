package com.lifelineai.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.lifelineai.dto.request.MedicineReminderRequest;
import com.lifelineai.dto.response.MedicineReminderResponse;
import com.lifelineai.service.MedicineReminderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/medicine-reminders")
@CrossOrigin(origins = "*")
public class MedicineReminderController {

    private final MedicineReminderService medicineReminderService;

    public MedicineReminderController(MedicineReminderService medicineReminderService) {
        this.medicineReminderService = medicineReminderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MedicineReminderResponse createReminder(
            @Valid @RequestBody MedicineReminderRequest request) {

        return medicineReminderService.createReminder(request);
    }

    @GetMapping
    public List<MedicineReminderResponse> getAllReminders() {

        return medicineReminderService.getAllReminders();
    }

    @GetMapping("/{reminderId}")
    public MedicineReminderResponse getReminderById(
            @PathVariable UUID reminderId) {

        return medicineReminderService.getReminderById(reminderId);
    }

    @GetMapping("/user/{userId}")
    public List<MedicineReminderResponse> getRemindersByUser(
            @PathVariable UUID userId) {

        return medicineReminderService.getRemindersByUser(userId);
    }

    @PutMapping("/{reminderId}")
    public MedicineReminderResponse updateReminder(
            @PathVariable UUID reminderId,
            @Valid @RequestBody MedicineReminderRequest request) {

        return medicineReminderService.updateReminder(reminderId, request);
    }

    @PatchMapping("/{reminderId}/taken")
    public MedicineReminderResponse markAsTaken(
            @PathVariable UUID reminderId) {

        return medicineReminderService.markAsTaken(reminderId);
    }

    @DeleteMapping("/{reminderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReminder(
            @PathVariable UUID reminderId) {

        medicineReminderService.deleteReminder(reminderId);
    }
}
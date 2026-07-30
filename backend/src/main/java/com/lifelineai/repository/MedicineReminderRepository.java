package com.lifelineai.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lifelineai.model.entity.MedicineReminder;
import com.lifelineai.model.enums.MedicineReminderStatus;

@Repository
public interface MedicineReminderRepository extends JpaRepository<MedicineReminder, UUID> {

    List<MedicineReminder> findAllByOrderByCreatedAtDesc();

    List<MedicineReminder> findAllByUserIdOrderByCreatedAtDesc(UUID userId);

    List<MedicineReminder> findAllByStatusOrderByCreatedAtDesc(
            MedicineReminderStatus status);

    List<MedicineReminder> findAllByUserIdAndStatusOrderByCreatedAtDesc(
            UUID userId,
            MedicineReminderStatus status);

    List<MedicineReminder> findAllByUserIdAndReminderTime(
            UUID userId,
            java.time.LocalTime reminderTime);
}
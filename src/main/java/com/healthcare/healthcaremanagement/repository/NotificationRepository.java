package com.healthcare.healthcaremanagement.repository;

import com.healthcare.healthcaremanagement.entity.Notification;
import com.healthcare.healthcaremanagement.entity.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<Notification> findByUserIdAndStatusOrderByCreatedAtDesc(Long userId, NotificationStatus status);
    Optional<Notification> findFirstByUserIdAndRelatedAppointmentId(Long userId, Long appointmentId);
    Optional<Notification> findFirstByUserIdAndRelatedFollowUpId(Long userId, Long followUpId);
}
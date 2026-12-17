package com.healthcare.healthcaremanagement.repository;

import com.healthcare.healthcaremanagement.entity.FollowUp;
import com.healthcare.healthcaremanagement.entity.enums.FollowUpStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface FollowUpRepository extends JpaRepository<FollowUp, Long> {
    List<FollowUp> findByPatientIdOrderByRecommendedDateDesc(Long patientId);
    List<FollowUp> findByDoctorIdOrderByRecommendedDateDesc(Long doctorId);
    List<FollowUp> findByStatusAndRecommendedDate(FollowUpStatus status, LocalDate date);
}
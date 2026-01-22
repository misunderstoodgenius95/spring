package com.gym.management.service;

import com.gym.management.exception.ResourceNotFoundException;
import com.gym.management.model.mongo.ProgressTracking;
import com.gym.management.repository.mongo.ProgressTrackingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProgressTrackingService {

    private final ProgressTrackingRepository progressTrackingRepository;

    public ProgressTracking createProgressTracking(ProgressTracking progressTracking) {
        progressTracking.onCreate();
        log.info("Creating new progress tracking for member id: {}", progressTracking.getMemberId());
        return progressTrackingRepository.save(progressTracking);
    }

    public ProgressTracking getProgressTrackingById(String id) {
        return progressTrackingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Progress tracking not found with id: " + id));
    }

    public List<ProgressTracking> getAllProgressTrackings() {
        return progressTrackingRepository.findAll();
    }

    public List<ProgressTracking> getProgressTrackingsByMemberId(Long memberId) {
        return progressTrackingRepository.findByMemberIdOrderByMeasurementDateDesc(memberId);
    }

    public List<ProgressTracking> getProgressTrackingsByDateRange(Long memberId, LocalDate startDate, LocalDate endDate) {
        return progressTrackingRepository.findByMemberIdAndMeasurementDateBetween(memberId, startDate, endDate);
    }

    public ProgressTracking getLatestProgressTracking(Long memberId) {
        return progressTrackingRepository.findTopByMemberIdOrderByMeasurementDateDesc(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("No progress tracking found for member id: " + memberId));
    }

    public long getProgressTrackingCount(Long memberId) {
        return progressTrackingRepository.countByMemberId(memberId);
    }

    public ProgressTracking updateProgressTracking(String id, ProgressTracking progressTrackingDetails) {
        ProgressTracking progressTracking = getProgressTrackingById(id);

        progressTracking.setMeasurementDate(progressTrackingDetails.getMeasurementDate());
        progressTracking.setBodyMeasurements(progressTrackingDetails.getBodyMeasurements());
        progressTracking.setFitnessMetrics(progressTrackingDetails.getFitnessMetrics());
        progressTracking.setStrengthRecords(progressTrackingDetails.getStrengthRecords());
        progressTracking.setGoalNotes(progressTrackingDetails.getGoalNotes());
        progressTracking.setMonthlyWorkouts(progressTrackingDetails.getMonthlyWorkouts());
        progressTracking.setTotalCaloriesBurned(progressTrackingDetails.getTotalCaloriesBurned());
        progressTracking.setPhotoUrl(progressTrackingDetails.getPhotoUrl());
        progressTracking.setNotes(progressTrackingDetails.getNotes());
        progressTracking.onUpdate();

        log.info("Updating progress tracking with id: {}", id);
        return progressTrackingRepository.save(progressTracking);
    }

    public void deleteProgressTracking(String id) {
        if (!progressTrackingRepository.existsById(id)) {
            throw new ResourceNotFoundException("Progress tracking not found with id: " + id);
        }
        progressTrackingRepository.deleteById(id);
        log.info("Deleted progress tracking with id: {}", id);
    }
}

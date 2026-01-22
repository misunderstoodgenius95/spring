package com.gym.management.service;

import com.gym.management.exception.ResourceNotFoundException;
import com.gym.management.model.mongo.WorkoutLog;
import com.gym.management.repository.mongo.WorkoutLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class WorkoutLogService {

    private final WorkoutLogRepository workoutLogRepository;

    public WorkoutLog createWorkoutLog(WorkoutLog workoutLog) {
        workoutLog.onCreate();
        log.info("Creating new workout log for member id: {}", workoutLog.getMemberId());
        return workoutLogRepository.save(workoutLog);
    }

    public WorkoutLog getWorkoutLogById(String id) {
        return workoutLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workout log not found with id: " + id));
    }

    public List<WorkoutLog> getAllWorkoutLogs() {
        return workoutLogRepository.findAll();
    }

    public List<WorkoutLog> getWorkoutLogsByMemberId(Long memberId) {
        return workoutLogRepository.findByMemberIdOrderByWorkoutDateDesc(memberId);
    }

    public List<WorkoutLog> getWorkoutLogsByDateRange(Long memberId, LocalDateTime startDate, LocalDateTime endDate) {
        return workoutLogRepository.findByMemberIdAndWorkoutDateBetween(memberId, startDate, endDate);
    }

    public List<WorkoutLog> getWorkoutLogsByType(Long memberId, WorkoutLog.WorkoutType workoutType) {
        return workoutLogRepository.findByMemberIdAndWorkoutType(memberId, workoutType);
    }

    public long getWorkoutCount(Long memberId) {
        return workoutLogRepository.countByMemberId(memberId);
    }

    public WorkoutLog updateWorkoutLog(String id, WorkoutLog workoutLogDetails) {
        WorkoutLog workoutLog = getWorkoutLogById(id);

        workoutLog.setWorkoutName(workoutLogDetails.getWorkoutName());
        workoutLog.setWorkoutDate(workoutLogDetails.getWorkoutDate());
        workoutLog.setDurationMinutes(workoutLogDetails.getDurationMinutes());
        workoutLog.setCaloriesBurned(workoutLogDetails.getCaloriesBurned());
        workoutLog.setTrainerName(workoutLogDetails.getTrainerName());
        workoutLog.setWorkoutType(workoutLogDetails.getWorkoutType());
        workoutLog.setDifficultyLevel(workoutLogDetails.getDifficultyLevel());
        workoutLog.setExercises(workoutLogDetails.getExercises());
        workoutLog.setNotes(workoutLogDetails.getNotes());
        workoutLog.setHeartRateAvg(workoutLogDetails.getHeartRateAvg());
        workoutLog.setHeartRateMax(workoutLogDetails.getHeartRateMax());
        workoutLog.setDistanceKm(workoutLogDetails.getDistanceKm());
        workoutLog.onUpdate();

        log.info("Updating workout log with id: {}", id);
        return workoutLogRepository.save(workoutLog);
    }

    public void deleteWorkoutLog(String id) {
        if (!workoutLogRepository.existsById(id)) {
            throw new ResourceNotFoundException("Workout log not found with id: " + id);
        }
        workoutLogRepository.deleteById(id);
        log.info("Deleted workout log with id: {}", id);
    }
}

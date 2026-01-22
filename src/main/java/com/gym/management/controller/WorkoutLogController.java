package com.gym.management.controller;

import com.gym.management.model.mongo.WorkoutLog;
import com.gym.management.service.WorkoutLogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/workout-logs")
@RequiredArgsConstructor
public class WorkoutLogController {

    private final WorkoutLogService workoutLogService;

    @PostMapping
    public ResponseEntity<WorkoutLog> createWorkoutLog(@Valid @RequestBody WorkoutLog workoutLog) {
        return new ResponseEntity<>(workoutLogService.createWorkoutLog(workoutLog), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutLog> getWorkoutLogById(@PathVariable String id) {
        return ResponseEntity.ok(workoutLogService.getWorkoutLogById(id));
    }

    @GetMapping
    public ResponseEntity<List<WorkoutLog>> getAllWorkoutLogs() {
        return ResponseEntity.ok(workoutLogService.getAllWorkoutLogs());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<WorkoutLog>> getWorkoutLogsByMemberId(@PathVariable Long memberId) {
        return ResponseEntity.ok(workoutLogService.getWorkoutLogsByMemberId(memberId));
    }

    @GetMapping("/member/{memberId}/date-range")
    public ResponseEntity<List<WorkoutLog>> getWorkoutLogsByDateRange(
            @PathVariable Long memberId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return ResponseEntity.ok(workoutLogService.getWorkoutLogsByDateRange(memberId, startDate, endDate));
    }

    @GetMapping("/member/{memberId}/type/{workoutType}")
    public ResponseEntity<List<WorkoutLog>> getWorkoutLogsByType(
            @PathVariable Long memberId,
            @PathVariable WorkoutLog.WorkoutType workoutType) {
        return ResponseEntity.ok(workoutLogService.getWorkoutLogsByType(memberId, workoutType));
    }

    @GetMapping("/member/{memberId}/count")
    public ResponseEntity<Map<String, Long>> getWorkoutCount(@PathVariable Long memberId) {
        long count = workoutLogService.getWorkoutCount(memberId);
        return ResponseEntity.ok(Map.of("count", count));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkoutLog> updateWorkoutLog(@PathVariable String id, @Valid @RequestBody WorkoutLog workoutLog) {
        return ResponseEntity.ok(workoutLogService.updateWorkoutLog(id, workoutLog));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkoutLog(@PathVariable String id) {
        workoutLogService.deleteWorkoutLog(id);
        return ResponseEntity.noContent().build();
    }
}

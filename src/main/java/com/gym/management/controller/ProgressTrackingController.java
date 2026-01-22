package com.gym.management.controller;

import com.gym.management.model.mongo.ProgressTracking;
import com.gym.management.service.ProgressTrackingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/progress-tracking")
@RequiredArgsConstructor
public class ProgressTrackingController {

    private final ProgressTrackingService progressTrackingService;

    @PostMapping
    public ResponseEntity<ProgressTracking> createProgressTracking(@Valid @RequestBody ProgressTracking progressTracking) {
        return new ResponseEntity<>(progressTrackingService.createProgressTracking(progressTracking), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProgressTracking> getProgressTrackingById(@PathVariable String id) {
        return ResponseEntity.ok(progressTrackingService.getProgressTrackingById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProgressTracking>> getAllProgressTrackings() {
        return ResponseEntity.ok(progressTrackingService.getAllProgressTrackings());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<ProgressTracking>> getProgressTrackingsByMemberId(@PathVariable Long memberId) {
        return ResponseEntity.ok(progressTrackingService.getProgressTrackingsByMemberId(memberId));
    }

    @GetMapping("/member/{memberId}/latest")
    public ResponseEntity<ProgressTracking> getLatestProgressTracking(@PathVariable Long memberId) {
        return ResponseEntity.ok(progressTrackingService.getLatestProgressTracking(memberId));
    }

    @GetMapping("/member/{memberId}/date-range")
    public ResponseEntity<List<ProgressTracking>> getProgressTrackingsByDateRange(
            @PathVariable Long memberId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(progressTrackingService.getProgressTrackingsByDateRange(memberId, startDate, endDate));
    }

    @GetMapping("/member/{memberId}/count")
    public ResponseEntity<Map<String, Long>> getProgressTrackingCount(@PathVariable Long memberId) {
        long count = progressTrackingService.getProgressTrackingCount(memberId);
        return ResponseEntity.ok(Map.of("count", count));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProgressTracking> updateProgressTracking(@PathVariable String id, @Valid @RequestBody ProgressTracking progressTracking) {
        return ResponseEntity.ok(progressTrackingService.updateProgressTracking(id, progressTracking));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgressTracking(@PathVariable String id) {
        progressTrackingService.deleteProgressTracking(id);
        return ResponseEntity.noContent().build();
    }
}

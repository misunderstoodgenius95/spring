package com.gym.management.controller;

import com.gym.management.model.postgres.Schedule;
import com.gym.management.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping
    public ResponseEntity<Schedule> createSchedule(@Valid @RequestBody Schedule schedule) {
        return new ResponseEntity<>(scheduleService.createSchedule(schedule), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Schedule> getScheduleById(@PathVariable Long id) {
        return ResponseEntity.ok(scheduleService.getScheduleById(id));
    }

    @GetMapping
    public ResponseEntity<List<Schedule>> getAllSchedules() {
        return ResponseEntity.ok(scheduleService.getAllSchedules());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<Schedule>> getSchedulesByMemberId(@PathVariable Long memberId) {
        return ResponseEntity.ok(scheduleService.getSchedulesByMemberId(memberId));
    }

    @GetMapping("/member/{memberId}/upcoming")
    public ResponseEntity<List<Schedule>> getUpcomingMemberSchedules(@PathVariable Long memberId) {
        return ResponseEntity.ok(scheduleService.getUpcomingMemberSchedules(memberId));
    }

    @GetMapping("/available")
    public ResponseEntity<List<Schedule>> getAvailableClasses() {
        return ResponseEntity.ok(scheduleService.getAvailableClasses());
    }

    @GetMapping("/trainer/{trainerName}")
    public ResponseEntity<List<Schedule>> getSchedulesByTrainer(@PathVariable String trainerName) {
        return ResponseEntity.ok(scheduleService.getSchedulesByTrainer(trainerName));
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<Schedule>> getSchedulesByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        return ResponseEntity.ok(scheduleService.getSchedulesByDateRange(startTime, endTime));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Schedule> updateSchedule(@PathVariable Long id, @Valid @RequestBody Schedule schedule) {
        return ResponseEntity.ok(scheduleService.updateSchedule(id, schedule));
    }

    @PatchMapping("/{id}/enroll")
    public ResponseEntity<Schedule> enrollMember(@PathVariable Long id) {
        return ResponseEntity.ok(scheduleService.enrollMember(id));
    }

    @PatchMapping("/{id}/cancel-enrollment")
    public ResponseEntity<Schedule> cancelEnrollment(@PathVariable Long id) {
        return ResponseEntity.ok(scheduleService.cancelEnrollment(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }
}

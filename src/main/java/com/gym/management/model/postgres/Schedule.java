package com.gym.management.model.postgres;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "schedules")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    @NotNull(message = "Member is required")
    private Member member;

    @NotBlank(message = "Class name is required")
    @Column(nullable = false)
    private String className;

    @NotBlank(message = "Trainer name is required")
    @Column(nullable = false)
    private String trainerName;

    @NotNull(message = "Start time is required")
    @Column(nullable = false)
    private LocalDateTime startTime;

    @NotNull(message = "End time is required")
    @Column(nullable = false)
    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClassType classType;

    @Column(nullable = false)
    private Integer maxCapacity;

    @Column(nullable = false)
    private Integer currentEnrollment;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ScheduleStatus status;

    @Column(nullable = false)
    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public enum ClassType {
        YOGA,
        PILATES,
        SPINNING,
        ZUMBA,
        CROSSFIT,
        BOXING,
        CARDIO,
        STRENGTH_TRAINING,
        FUNCTIONAL_TRAINING,
        PERSONAL_TRAINING,
        GROUP_FITNESS,
        SWIMMING,
        MARTIAL_ARTS,
        OTHER
    }

    public enum ScheduleStatus {
        SCHEDULED,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED,
        FULL
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) {
            status = ScheduleStatus.SCHEDULED;
        }
        if (currentEnrollment == null) {
            currentEnrollment = 0;
        }
    }

    public boolean isFull() {
        return currentEnrollment >= maxCapacity;
    }

    public boolean canEnroll() {
        return !isFull() && status == ScheduleStatus.SCHEDULED;
    }
}

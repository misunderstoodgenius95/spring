package com.gym.management.model.mongo;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "workout_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutLog {

    @Id
    private String id;

    @NotNull(message = "Member ID is required")
    private Long memberId;

    @NotNull(message = "Workout date is required")
    private LocalDateTime workoutDate;

    private String workoutName;

    private Integer durationMinutes;

    private Double caloriesBurned;

    private String trainerName;

    private WorkoutType workoutType;

    private DifficultyLevel difficultyLevel;

    private List<ExerciseSet> exercises;

    private String notes;

    private Integer heartRateAvg;

    private Integer heartRateMax;

    private Double distanceKm;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public enum WorkoutType {
        STRENGTH,
        CARDIO,
        FLEXIBILITY,
        BALANCE,
        HIIT,
        ENDURANCE,
        CROSSFIT,
        YOGA,
        PILATES,
        SPORTS,
        MIXED
    }

    public enum DifficultyLevel {
        BEGINNER,
        INTERMEDIATE,
        ADVANCED,
        EXPERT
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ExerciseSet {
        private String exerciseName;
        private String exerciseId;
        private Integer sets;
        private Integer reps;
        private Double weightKg;
        private Integer durationSeconds;
        private String notes;
        private Boolean completed;
    }

    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

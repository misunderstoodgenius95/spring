package com.gym.management.model.mongo;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

@Document(collection = "progress_tracking")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProgressTracking {

    @Id
    private String id;

    @NotNull(message = "Member ID is required")
    private Long memberId;

    @NotNull(message = "Measurement date is required")
    private LocalDate measurementDate;

    private BodyMeasurements bodyMeasurements;

    private FitnessMetrics fitnessMetrics;

    private Map<String, Double> strengthRecords;

    private String goalNotes;

    private Integer monthlyWorkouts;

    private Double totalCaloriesBurned;

    private String photoUrl;

    private String notes;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BodyMeasurements {
        private Double weightKg;
        private Double heightCm;
        private Double bodyFatPercentage;
        private Double muscleMassKg;
        private Double bmi;
        private Double chestCm;
        private Double waistCm;
        private Double hipsCm;
        private Double thighsCm;
        private Double armsCm;
        private Double calfsCm;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FitnessMetrics {
        private Integer restingHeartRate;
        private Integer vo2Max;
        private Integer pushUps;
        private Integer pullUps;
        private Integer sitUps;
        private Double plankSeconds;
        private Double runTimeMinutes5k;
        private Double runTimeMinutes10k;
        private Double flexibilityCm;
    }

    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Double calculateBMI() {
        if (bodyMeasurements != null &&
            bodyMeasurements.getWeightKg() != null &&
            bodyMeasurements.getHeightCm() != null) {
            double heightM = bodyMeasurements.getHeightCm() / 100.0;
            return bodyMeasurements.getWeightKg() / (heightM * heightM);
        }
        return null;
    }
}

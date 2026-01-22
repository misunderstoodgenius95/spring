package com.gym.management.model.mongo;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "exercises")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Exercise {

    @Id
    private String id;

    @NotBlank(message = "Exercise name is required")
    private String name;

    private String description;

    private ExerciseCategory category;

    private List<String> targetMuscles;

    private List<String> equipment;

    private DifficultyLevel difficulty;

    private String videoUrl;

    private List<String> imageUrls;

    private String instructions;

    private List<String> tips;

    private List<String> commonMistakes;

    private Integer caloriesPerMinute;

    private Boolean isCompound;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public enum ExerciseCategory {
        CHEST,
        BACK,
        SHOULDERS,
        ARMS,
        LEGS,
        CORE,
        CARDIO,
        FULL_BODY,
        FLEXIBILITY,
        PLYOMETRICS,
        OLYMPIC_LIFTS
    }

    public enum DifficultyLevel {
        BEGINNER,
        INTERMEDIATE,
        ADVANCED,
        EXPERT
    }

    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (isCompound == null) {
            isCompound = false;
        }
    }

    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

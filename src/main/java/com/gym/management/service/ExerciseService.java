package com.gym.management.service;

import com.gym.management.exception.ResourceNotFoundException;
import com.gym.management.model.mongo.Exercise;
import com.gym.management.repository.mongo.ExerciseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public Exercise createExercise(Exercise exercise) {
        exercise.onCreate();
        log.info("Creating new exercise: {}", exercise.getName());
        return exerciseRepository.save(exercise);
    }

    public Exercise getExerciseById(String id) {
        return exerciseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exercise not found with id: " + id));
    }

    public List<Exercise> getAllExercises() {
        return exerciseRepository.findAll();
    }

    public List<Exercise> getExercisesByCategory(Exercise.ExerciseCategory category) {
        return exerciseRepository.findByCategory(category);
    }

    public List<Exercise> getExercisesByDifficulty(Exercise.DifficultyLevel difficulty) {
        return exerciseRepository.findByDifficulty(difficulty);
    }

    public List<Exercise> searchExercisesByName(String name) {
        return exerciseRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Exercise> getExercisesByTargetMuscle(String muscle) {
        return exerciseRepository.findByTargetMuscle(muscle);
    }

    public List<Exercise> getExercisesByEquipment(String equipment) {
        return exerciseRepository.findByEquipment(equipment);
    }

    public List<Exercise> getCompoundExercises() {
        return exerciseRepository.findByIsCompound(true);
    }

    public Exercise updateExercise(String id, Exercise exerciseDetails) {
        Exercise exercise = getExerciseById(id);

        exercise.setName(exerciseDetails.getName());
        exercise.setDescription(exerciseDetails.getDescription());
        exercise.setCategory(exerciseDetails.getCategory());
        exercise.setTargetMuscles(exerciseDetails.getTargetMuscles());
        exercise.setEquipment(exerciseDetails.getEquipment());
        exercise.setDifficulty(exerciseDetails.getDifficulty());
        exercise.setVideoUrl(exerciseDetails.getVideoUrl());
        exercise.setImageUrls(exerciseDetails.getImageUrls());
        exercise.setInstructions(exerciseDetails.getInstructions());
        exercise.setTips(exerciseDetails.getTips());
        exercise.setCommonMistakes(exerciseDetails.getCommonMistakes());
        exercise.setCaloriesPerMinute(exerciseDetails.getCaloriesPerMinute());
        exercise.setIsCompound(exerciseDetails.getIsCompound());
        exercise.onUpdate();

        log.info("Updating exercise with id: {}", id);
        return exerciseRepository.save(exercise);
    }

    public void deleteExercise(String id) {
        if (!exerciseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Exercise not found with id: " + id);
        }
        exerciseRepository.deleteById(id);
        log.info("Deleted exercise with id: {}", id);
    }
}

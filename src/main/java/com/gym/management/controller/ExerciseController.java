package com.gym.management.controller;

import com.gym.management.model.mongo.Exercise;
import com.gym.management.service.ExerciseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/exercises")
@RequiredArgsConstructor
public class ExerciseController {

    private final ExerciseService exerciseService;

    @PostMapping
    public ResponseEntity<Exercise> createExercise(@Valid @RequestBody Exercise exercise) {
        return new ResponseEntity<>(exerciseService.createExercise(exercise), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exercise> getExerciseById(@PathVariable String id) {
        return ResponseEntity.ok(exerciseService.getExerciseById(id));
    }

    @GetMapping
    public ResponseEntity<List<Exercise>> getAllExercises() {
        return ResponseEntity.ok(exerciseService.getAllExercises());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Exercise>> getExercisesByCategory(@PathVariable Exercise.ExerciseCategory category) {
        return ResponseEntity.ok(exerciseService.getExercisesByCategory(category));
    }

    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<List<Exercise>> getExercisesByDifficulty(@PathVariable Exercise.DifficultyLevel difficulty) {
        return ResponseEntity.ok(exerciseService.getExercisesByDifficulty(difficulty));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Exercise>> searchExercises(@RequestParam String name) {
        return ResponseEntity.ok(exerciseService.searchExercisesByName(name));
    }

    @GetMapping("/muscle/{muscle}")
    public ResponseEntity<List<Exercise>> getExercisesByTargetMuscle(@PathVariable String muscle) {
        return ResponseEntity.ok(exerciseService.getExercisesByTargetMuscle(muscle));
    }

    @GetMapping("/equipment/{equipment}")
    public ResponseEntity<List<Exercise>> getExercisesByEquipment(@PathVariable String equipment) {
        return ResponseEntity.ok(exerciseService.getExercisesByEquipment(equipment));
    }

    @GetMapping("/compound")
    public ResponseEntity<List<Exercise>> getCompoundExercises() {
        return ResponseEntity.ok(exerciseService.getCompoundExercises());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Exercise> updateExercise(@PathVariable String id, @Valid @RequestBody Exercise exercise) {
        return ResponseEntity.ok(exerciseService.updateExercise(id, exercise));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExercise(@PathVariable String id) {
        exerciseService.deleteExercise(id);
        return ResponseEntity.noContent().build();
    }
}

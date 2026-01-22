package com.gym.management.repository.mongo;

import com.gym.management.model.mongo.Exercise;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExerciseRepository extends MongoRepository<Exercise, String> {

    List<Exercise> findByCategory(Exercise.ExerciseCategory category);

    List<Exercise> findByDifficulty(Exercise.DifficultyLevel difficulty);

    List<Exercise> findByNameContainingIgnoreCase(String name);

    @Query("{ 'targetMuscles': { $in: [?0] } }")
    List<Exercise> findByTargetMuscle(String muscle);

    @Query("{ 'equipment': { $in: [?0] } }")
    List<Exercise> findByEquipment(String equipment);

    @Query("{ 'category': ?0, 'difficulty': ?1 }")
    List<Exercise> findByCategoryAndDifficulty(Exercise.ExerciseCategory category, Exercise.DifficultyLevel difficulty);

    List<Exercise> findByIsCompound(Boolean isCompound);
}

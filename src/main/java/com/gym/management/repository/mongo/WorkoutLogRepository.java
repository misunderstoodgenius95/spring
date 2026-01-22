package com.gym.management.repository.mongo;

import com.gym.management.model.mongo.WorkoutLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WorkoutLogRepository extends MongoRepository<WorkoutLog, String> {

    List<WorkoutLog> findByMemberId(Long memberId);

    List<WorkoutLog> findByMemberIdOrderByWorkoutDateDesc(Long memberId);

    List<WorkoutLog> findByWorkoutType(WorkoutLog.WorkoutType workoutType);

    @Query("{ 'memberId': ?0, 'workoutDate': { $gte: ?1, $lte: ?2 } }")
    List<WorkoutLog> findByMemberIdAndWorkoutDateBetween(Long memberId, LocalDateTime startDate, LocalDateTime endDate);

    @Query("{ 'workoutDate': { $gte: ?0, $lte: ?1 } }")
    List<WorkoutLog> findWorkoutsBetweenDates(LocalDateTime startDate, LocalDateTime endDate);

    @Query("{ 'memberId': ?0, 'workoutType': ?1 }")
    List<WorkoutLog> findByMemberIdAndWorkoutType(Long memberId, WorkoutLog.WorkoutType workoutType);

    long countByMemberId(Long memberId);

    @Query(value = "{ 'memberId': ?0 }", count = true)
    long countMemberWorkouts(Long memberId);
}

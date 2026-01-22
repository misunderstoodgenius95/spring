package com.gym.management.repository.mongo;

import com.gym.management.model.mongo.ProgressTracking;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProgressTrackingRepository extends MongoRepository<ProgressTracking, String> {

    List<ProgressTracking> findByMemberId(Long memberId);

    List<ProgressTracking> findByMemberIdOrderByMeasurementDateDesc(Long memberId);

    @Query("{ 'memberId': ?0, 'measurementDate': { $gte: ?1, $lte: ?2 } }")
    List<ProgressTracking> findByMemberIdAndMeasurementDateBetween(Long memberId, LocalDate startDate, LocalDate endDate);

    Optional<ProgressTracking> findTopByMemberIdOrderByMeasurementDateDesc(Long memberId);

    @Query("{ 'memberId': ?0 }")
    List<ProgressTracking> findMemberProgressHistory(Long memberId);

    long countByMemberId(Long memberId);
}

package com.gym.management.repository.postgres;

import com.gym.management.model.postgres.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    List<Schedule> findByMemberId(Long memberId);

    List<Schedule> findByClassType(Schedule.ClassType classType);

    List<Schedule> findByStatus(Schedule.ScheduleStatus status);

    List<Schedule> findByTrainerName(String trainerName);

    @Query("SELECT s FROM Schedule s WHERE s.startTime >= :startTime AND s.endTime <= :endTime ORDER BY s.startTime")
    List<Schedule> findSchedulesBetweenDates(LocalDateTime startTime, LocalDateTime endTime);

    @Query("SELECT s FROM Schedule s WHERE s.member.id = :memberId AND s.startTime >= :startTime ORDER BY s.startTime")
    List<Schedule> findUpcomingMemberSchedules(Long memberId, LocalDateTime startTime);

    @Query("SELECT s FROM Schedule s WHERE s.status = 'SCHEDULED' AND s.currentEnrollment < s.maxCapacity")
    List<Schedule> findAvailableClasses();

    List<Schedule> findByClassNameContainingIgnoreCase(String className);
}

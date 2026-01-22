package com.gym.management.service;

import com.gym.management.exception.ResourceNotFoundException;
import com.gym.management.model.postgres.Schedule;
import com.gym.management.repository.postgres.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public Schedule createSchedule(Schedule schedule) {
        log.info("Creating new schedule for class: {}", schedule.getClassName());
        return scheduleRepository.save(schedule);
    }

    @Transactional(readOnly = true)
    public Schedule getScheduleById(Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Schedule> getSchedulesByMemberId(Long memberId) {
        return scheduleRepository.findByMemberId(memberId);
    }

    @Transactional(readOnly = true)
    public List<Schedule> getUpcomingMemberSchedules(Long memberId) {
        return scheduleRepository.findUpcomingMemberSchedules(memberId, LocalDateTime.now());
    }

    @Transactional(readOnly = true)
    public List<Schedule> getSchedulesByDateRange(LocalDateTime startTime, LocalDateTime endTime) {
        return scheduleRepository.findSchedulesBetweenDates(startTime, endTime);
    }

    @Transactional(readOnly = true)
    public List<Schedule> getAvailableClasses() {
        return scheduleRepository.findAvailableClasses();
    }

    @Transactional(readOnly = true)
    public List<Schedule> getSchedulesByTrainer(String trainerName) {
        return scheduleRepository.findByTrainerName(trainerName);
    }

    public Schedule updateSchedule(Long id, Schedule scheduleDetails) {
        Schedule schedule = getScheduleById(id);

        schedule.setClassName(scheduleDetails.getClassName());
        schedule.setTrainerName(scheduleDetails.getTrainerName());
        schedule.setStartTime(scheduleDetails.getStartTime());
        schedule.setEndTime(scheduleDetails.getEndTime());
        schedule.setClassType(scheduleDetails.getClassType());
        schedule.setMaxCapacity(scheduleDetails.getMaxCapacity());
        schedule.setLocation(scheduleDetails.getLocation());
        schedule.setDescription(scheduleDetails.getDescription());
        schedule.setStatus(scheduleDetails.getStatus());

        log.info("Updating schedule with id: {}", id);
        return scheduleRepository.save(schedule);
    }

    public Schedule enrollMember(Long scheduleId) {
        Schedule schedule = getScheduleById(scheduleId);

        if (!schedule.canEnroll()) {
            throw new IllegalStateException("Cannot enroll in this class");
        }

        schedule.setCurrentEnrollment(schedule.getCurrentEnrollment() + 1);

        if (schedule.isFull()) {
            schedule.setStatus(Schedule.ScheduleStatus.FULL);
        }

        log.info("Enrolled member in schedule id: {}", scheduleId);
        return scheduleRepository.save(schedule);
    }

    public Schedule cancelEnrollment(Long scheduleId) {
        Schedule schedule = getScheduleById(scheduleId);

        if (schedule.getCurrentEnrollment() > 0) {
            schedule.setCurrentEnrollment(schedule.getCurrentEnrollment() - 1);

            if (schedule.getStatus() == Schedule.ScheduleStatus.FULL) {
                schedule.setStatus(Schedule.ScheduleStatus.SCHEDULED);
            }

            log.info("Cancelled enrollment in schedule id: {}", scheduleId);
            return scheduleRepository.save(schedule);
        }

        throw new IllegalStateException("No enrollments to cancel");
    }

    public void deleteSchedule(Long id) {
        if (!scheduleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Schedule not found with id: " + id);
        }
        scheduleRepository.deleteById(id);
        log.info("Deleted schedule with id: {}", id);
    }
}

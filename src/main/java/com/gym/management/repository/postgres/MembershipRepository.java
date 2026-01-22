package com.gym.management.repository.postgres;

import com.gym.management.model.postgres.Membership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {

    List<Membership> findByMemberId(Long memberId);

    List<Membership> findByStatus(Membership.MembershipStatus status);

    List<Membership> findByMemberIdAndStatus(Long memberId, Membership.MembershipStatus status);

    @Query("SELECT m FROM Membership m WHERE m.endDate < :date AND m.status = 'ACTIVE'")
    List<Membership> findExpiredMemberships(LocalDate date);

    @Query("SELECT m FROM Membership m WHERE m.endDate BETWEEN :startDate AND :endDate")
    List<Membership> findExpiringMemberships(LocalDate startDate, LocalDate endDate);

    @Query("SELECT m FROM Membership m WHERE m.member.id = :memberId ORDER BY m.endDate DESC")
    List<Membership> findMemberMembershipsOrderByEndDate(Long memberId);
}

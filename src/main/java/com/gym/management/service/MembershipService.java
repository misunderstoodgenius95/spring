package com.gym.management.service;

import com.gym.management.exception.ResourceNotFoundException;
import com.gym.management.model.postgres.Membership;
import com.gym.management.repository.postgres.MembershipRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class MembershipService {

    private final MembershipRepository membershipRepository;

    public Membership createMembership(Membership membership) {
        log.info("Creating new membership for member id: {}", membership.getMember().getId());
        return membershipRepository.save(membership);
    }

    @Transactional(readOnly = true)
    public Membership getMembershipById(Long id) {
        return membershipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Membership> getAllMemberships() {
        return membershipRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Membership> getMembershipsByMemberId(Long memberId) {
        return membershipRepository.findByMemberId(memberId);
    }

    @Transactional(readOnly = true)
    public List<Membership> getActiveMembershipsByMemberId(Long memberId) {
        return membershipRepository.findByMemberIdAndStatus(memberId, Membership.MembershipStatus.ACTIVE);
    }

    @Transactional(readOnly = true)
    public List<Membership> getExpiringMemberships(int daysAhead) {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(daysAhead);
        return membershipRepository.findExpiringMemberships(today, endDate);
    }

    public Membership updateMembership(Long id, Membership membershipDetails) {
        Membership membership = getMembershipById(id);

        membership.setType(membershipDetails.getType());
        membership.setStartDate(membershipDetails.getStartDate());
        membership.setEndDate(membershipDetails.getEndDate());
        membership.setPrice(membershipDetails.getPrice());
        membership.setStatus(membershipDetails.getStatus());
        membership.setSessionsIncluded(membershipDetails.getSessionsIncluded());
        membership.setSessionsUsed(membershipDetails.getSessionsUsed());
        membership.setAutoRenew(membershipDetails.getAutoRenew());

        log.info("Updating membership with id: {}", id);
        return membershipRepository.save(membership);
    }

    public void incrementSessionsUsed(Long membershipId) {
        Membership membership = getMembershipById(membershipId);
        if (membership.getSessionsIncluded() != null) {
            membership.setSessionsUsed(membership.getSessionsUsed() + 1);
            membershipRepository.save(membership);
            log.info("Incremented sessions used for membership id: {}", membershipId);
        }
    }

    public void expireMemberships() {
        List<Membership> expired = membershipRepository.findExpiredMemberships(LocalDate.now());
        expired.forEach(membership -> {
            membership.setStatus(Membership.MembershipStatus.EXPIRED);
            log.info("Expired membership id: {}", membership.getId());
        });
        membershipRepository.saveAll(expired);
    }

    public void cancelMembership(Long id) {
        Membership membership = getMembershipById(id);
        membership.setStatus(Membership.MembershipStatus.CANCELLED);
        membershipRepository.save(membership);
        log.info("Cancelled membership with id: {}", id);
    }

    public void deleteMembership(Long id) {
        if (!membershipRepository.existsById(id)) {
            throw new ResourceNotFoundException("Membership not found with id: " + id);
        }
        membershipRepository.deleteById(id);
        log.info("Deleted membership with id: {}", id);
    }
}

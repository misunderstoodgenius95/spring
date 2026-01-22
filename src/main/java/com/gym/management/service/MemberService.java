package com.gym.management.service;

import com.gym.management.exception.ResourceNotFoundException;
import com.gym.management.model.postgres.Member;
import com.gym.management.repository.postgres.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class MemberService {

    private final MemberRepository memberRepository;

    public Member createMember(Member member) {
        if (memberRepository.existsByEmail(member.getEmail())) {
            throw new IllegalArgumentException("Member with email " + member.getEmail() + " already exists");
        }
        log.info("Creating new member: {} {}", member.getFirstName(), member.getLastName());
        return memberRepository.save(member);
    }

    @Transactional(readOnly = true)
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public Member getMemberByEmail(String email) {
        return memberRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with email: " + email));
    }

    @Transactional(readOnly = true)
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Member> getActiveMembers() {
        return memberRepository.findByActive(true);
    }

    @Transactional(readOnly = true)
    public List<Member> searchMembersByName(String name) {
        return memberRepository.searchByName(name);
    }

    public Member updateMember(Long id, Member memberDetails) {
        Member member = getMemberById(id);

        member.setFirstName(memberDetails.getFirstName());
        member.setLastName(memberDetails.getLastName());
        member.setPhone(memberDetails.getPhone());
        member.setAddress(memberDetails.getAddress());
        member.setEmergencyContact(memberDetails.getEmergencyContact());
        member.setEmergencyPhone(memberDetails.getEmergencyPhone());
        member.setMedicalNotes(memberDetails.getMedicalNotes());

        if (memberDetails.getActive() != null) {
            member.setActive(memberDetails.getActive());
        }

        log.info("Updating member with id: {}", id);
        return memberRepository.save(member);
    }

    public void deactivateMember(Long id) {
        Member member = getMemberById(id);
        member.setActive(false);
        memberRepository.save(member);
        log.info("Deactivated member with id: {}", id);
    }

    public void deleteMember(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new ResourceNotFoundException("Member not found with id: " + id);
        }
        memberRepository.deleteById(id);
        log.info("Deleted member with id: {}", id);
    }
}

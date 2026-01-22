package com.gym.management.controller;

import com.gym.management.model.postgres.Membership;
import com.gym.management.service.MembershipService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/memberships")
@RequiredArgsConstructor
public class MembershipController {

    private final MembershipService membershipService;

    @PostMapping
    public ResponseEntity<Membership> createMembership(@Valid @RequestBody Membership membership) {
        return new ResponseEntity<>(membershipService.createMembership(membership), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Membership> getMembershipById(@PathVariable Long id) {
        return ResponseEntity.ok(membershipService.getMembershipById(id));
    }

    @GetMapping
    public ResponseEntity<List<Membership>> getAllMemberships() {
        return ResponseEntity.ok(membershipService.getAllMemberships());
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<Membership>> getMembershipsByMemberId(
            @PathVariable Long memberId,
            @RequestParam(required = false) Boolean activeOnly) {
        if (activeOnly != null && activeOnly) {
            return ResponseEntity.ok(membershipService.getActiveMembershipsByMemberId(memberId));
        }
        return ResponseEntity.ok(membershipService.getMembershipsByMemberId(memberId));
    }

    @GetMapping("/expiring")
    public ResponseEntity<List<Membership>> getExpiringMemberships(@RequestParam(defaultValue = "30") int daysAhead) {
        return ResponseEntity.ok(membershipService.getExpiringMemberships(daysAhead));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Membership> updateMembership(@PathVariable Long id, @Valid @RequestBody Membership membership) {
        return ResponseEntity.ok(membershipService.updateMembership(id, membership));
    }

    @PatchMapping("/{id}/use-session")
    public ResponseEntity<Void> useSession(@PathVariable Long id) {
        membershipService.incrementSessionsUsed(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelMembership(@PathVariable Long id) {
        membershipService.cancelMembership(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMembership(@PathVariable Long id) {
        membershipService.deleteMembership(id);
        return ResponseEntity.noContent().build();
    }
}

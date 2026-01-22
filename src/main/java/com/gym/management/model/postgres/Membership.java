package com.gym.management.model.postgres;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "memberships")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Membership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    @NotNull(message = "Member is required")
    private Member member;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "Membership type is required")
    private MembershipType type;

    @NotNull(message = "Start date is required")
    @Column(nullable = false)
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MembershipStatus status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    private Integer sessionsIncluded;

    private Integer sessionsUsed;

    private Boolean autoRenew;

    public enum MembershipType {
        MONTHLY,
        QUARTERLY,
        SEMI_ANNUAL,
        ANNUAL,
        DAY_PASS,
        PERSONAL_TRAINING_10,
        PERSONAL_TRAINING_20,
        PERSONAL_TRAINING_30
    }

    public enum MembershipStatus {
        ACTIVE,
        EXPIRED,
        SUSPENDED,
        CANCELLED
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) {
            status = MembershipStatus.ACTIVE;
        }
        if (sessionsUsed == null) {
            sessionsUsed = 0;
        }
        if (autoRenew == null) {
            autoRenew = false;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(endDate);
    }

    public boolean hasSessionsRemaining() {
        if (sessionsIncluded == null) {
            return true;
        }
        return sessionsUsed < sessionsIncluded;
    }
}

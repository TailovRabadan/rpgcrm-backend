package com.rpgcrm.backend.entity;

import jakarta.persistence.*;
import lombok.*;


import java.math.BigDecimal;
import java.time.Instant;

/**
 * Entities for "treasury_requests" table
 * Used for storing requests on purchases from employees, departments or branches
 */

@Entity
@Table(name = "treasury_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class TreasuryRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "guild_id", nullable = false)
    private Guild guild;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "requested_by_hero_id", nullable = false)
    private Hero requestedByHero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by_hero_id")
    private Hero reviewedByHero;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(columnDefinition = "TEXT")
    private  String description;

    @Column(name = "gold_cost", nullable = false)
    private Integer goldCost;

    @Column(name = "real_budget_estimate", precision = 12, scale = 2)
    private BigDecimal realBudgetEstimate;

    @Column(nullable = false, length = 20)
    @Builder.Default
    private String status = "PENDING";

    @Column(name = "reviewer_comment", columnDefinition = "TEXT")
    private String reviewerComment;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "reviewed_at")
    private Instant reviewedAt;

    @Column(name = "resolved_at")
    private Instant resolvedAt;

    @PrePersist
    protected void onCreate() {
        if(this.createdAt == null){
            this.createdAt = Instant.now();
        }
    }
}

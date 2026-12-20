package com.rpgcrm.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

/**
 * Entities for "bosses" table
 * Used to store bosses' information
 */

@Entity
@Table(name = "bosses")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Boss {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "guild_id")
    private Guild guild;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "max_hp", nullable = false)
    private Integer maxHp;

    @Column(name = "current_hp", nullable = false)
    private Integer currentHp;

    @Column(name = "reward_gold", nullable = false)
    @Builder.Default
    private Integer rewardGold = 0;

    @Column(nullable = false, length = 20)
    @Builder.Default
    private String status = "ACTIVE";

    private Instant deadline;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate(){
        if(this.createdAt == null){
            this.createdAt = Instant.now();
        }
    }
}

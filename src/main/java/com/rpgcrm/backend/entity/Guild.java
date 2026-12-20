package com.rpgcrm.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Guild (branches) entities to separate organizations on their branches
 * Needed to track the contribution of branches individually
 * organizations -> guilds -> departments -> heroes
 * (organizations -> branches -> departments -> employees)
 */

@Entity
@Table(name = "guilds")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

//  entities for "guilds" table
//
//  id    BIGSERIAL
//  organization_id <- organizations.id    BIGINT NOT NULL
//  name    VARCHAR(100) NOT NULL
//  city    VARCHAR(100)
//  treasury_gold    INT NOT NULL CHECK >= 0
//  created_at    TIMESTAMPTZ

public class Guild {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 100)
    private String city;

    @Column(name = "treasury_gold", nullable = false)
    @Builder.Default
    private  Integer treasuryGold = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "guild", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Department> departments = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null){
            this.createdAt = Instant.now();
        }
    }
}

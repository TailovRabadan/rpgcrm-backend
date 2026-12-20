package com.rpgcrm.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Organization entities for organizations table
 * Needed to track the contribution of every organization generally
 * organizations -> guilds -> departments -> heroes
 * (organizations -> branches -> departments -> employees)
 */

@Entity
@Table(name = "organizations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

// entities for "organizations" table
//
//  id    BIGSERIAL
//  name    VARCHAR(100) NOT NULL
//  created_at    TIMESTAMPTZ NOT NULL

public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "organization", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Guild> guilds = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null){
            this.createdAt = Instant.now();
        }
    }
}
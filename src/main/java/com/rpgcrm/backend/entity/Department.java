package com.rpgcrm.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

/**
 * Department entities to separate guilds on their departments
 * Needed to track contribution of different departments inside the branch (guild)
 * organizations -> guilds -> departments -> heroes
 * (organizations -> branches -> departments -> employees)
 */

@Entity
@Table(name = "departments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

// entities for "departments" table.
//  id    BIGSERIAL
//  guild_id <- guilds.id    BIGINT NOT NULL
//  name    VARCHAR(100) NOT NULL
//  department_type    VARCHAR(30) NOT NULL
//  created_at    TIMESTAMPTZ NOT NULL

public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "guild_id", nullable = false)
    private Guild guild;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "department_type", nullable = false, length = 30)
    @Builder.Default
    private String departmentType = "OTHER";

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate(){
        if (this.createdAt == null){
            this.createdAt = Instant.now();
        }
    }
}

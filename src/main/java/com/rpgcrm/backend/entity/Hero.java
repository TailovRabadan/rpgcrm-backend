package com.rpgcrm.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.jmx.export.annotation.ManagedAttribute;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

/**
 * Entities for "heroes" table
 * Used to store and connect all information regarding in-game characters of each employee
 */

@Entity
@Table(name = "heroes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Hero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "guild_id", nullable = false)
    private Guild guild;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "character_class_id", nullable = false)
    private CharacterClass characterClass;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "current_level", nullable = false)
    @Builder.Default
    private Integer currentLevel = 1;

    @Column(nullable = false)
    @Builder.Default
    private Integer gold = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "hero_roles",
            joinColumns = @JoinColumn(name = "hero_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @Builder.Default
    private Set<Role> roles = new HashSet<>();

    @PrePersist
    protected  void onCreate(){
        if(this.createdAt == null){
            this.createdAt = Instant.now();
        }
    }
}

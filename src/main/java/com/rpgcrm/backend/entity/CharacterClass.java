package com.rpgcrm.backend.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entities for "character_classes" table
 * Used for storing information regarding classes and key for animations
 */

@Entity
@Table(name = "character_classes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CharacterClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 255)
    private String description;

    @Column(name = "idle_animation_key", nullable = false, length = 100)
    private String idleAnimationKey;

}

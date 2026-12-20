package com.rpgcrm.backend.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 *  Entities for "permissions" table
 *  Used for storing the roles permissions
 */

@Entity
@Table(name = "permissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(length = 255)
    private String description;

}


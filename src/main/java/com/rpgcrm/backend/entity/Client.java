package com.rpgcrm.backend.entity;

import  jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

/**
 * Entities for "clients" table
 * Used to store information about clients
 */

@Entity
@Table(name = "clients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "guild_id", nullable = false)
    private Guild guild;

    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;

    @Column(name = "company_name", length = 120)
    private String companyName;

    @Column(name = "contact_info", length = 255)
    private String contactInfo;

    @Column(nullable = false, length = 20)
    @Builder.Default
    private String status = "LEAD";

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null){
            this.createdAt = Instant.now();
        }
    }
}

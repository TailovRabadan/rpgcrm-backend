package com.rpgcrm.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.Instant;

public record CreateQuestRequest(
        @NotNull(message = "Department ID is required")
        Long departmentId,

        Long bossId,
        Long clientId,

        @NotBlank(message = "Quest title is required")
        @Size(max = 150)
        String title,

        String description,

        @NotBlank
        String difficulty,

        @Min(0)
        Integer xpReward,

        @Min(0)
        Integer baseDamage,

        Instant dueDate
) {}

package com.rpgcrm.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.Instant;

public record CreateBossRequest(
    @NotNull(message = "Organization ID is required")
    Long organizationId,

    Long guildId,
    Long departmentId,

    @NotBlank(message = "Boss name is required")
    @Size(max = 120)
    String name,

    String description,

    @NotNull @Min(1)
    Integer maxHp,

    @Min(0)
    Integer rewardGold,

    Instant deadline

) {}

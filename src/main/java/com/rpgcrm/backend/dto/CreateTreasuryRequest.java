package com.rpgcrm.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateTreasuryRequest(
        @NotNull Long guildId,
        @NotNull Long requestedByHeroId,

        @NotBlank @Size(max = 150)
        String title,

        String description,

        @NotNull @Min(1)
        Integer goldCost

) {}


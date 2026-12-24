package com.rpgcrm.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 *
 * @param reviewerHeroId
 * @param decision
 * @param comment
 * use only "APPROVED" or "REJECTED" for decision param
 */

public record ReviewTreasuryRequest(
        @NotNull Long reviewerHeroId,
        @NotBlank String decision,
        String comment
) { }

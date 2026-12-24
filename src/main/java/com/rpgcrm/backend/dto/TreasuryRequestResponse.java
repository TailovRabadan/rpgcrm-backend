package com.rpgcrm.backend.dto;

import com.rpgcrm.backend.entity.TreasuryRequest;
import java.math.BigDecimal;
import java.time.Instant;

public record TreasuryRequestResponse(
        Long id,
        Long guildId,
        String requestedByUsername,
        String reviewedByUsername,
        String title,
        String description,
        Integer goldCost,
        BigDecimal realBudgetEstimate,
        String status,
        String reviewerComment,
        Instant createdAt,
        Instant reviewedAt
) {
    public static TreasuryRequestResponse fromEntity(TreasuryRequest request){
        return  new TreasuryRequestResponse(
                request.getId(),
                request.getGuild().getId(),
                request.getRequestedByHero().getUsername(),
                request.getReviewedByHero() != null? request.getReviewedByHero().getUsername() : null,
                request.getTitle(),
                request.getDescription(),
                request.getGoldCost(),
                request.getRealBudgetEstimate(),
                request.getStatus(),
                request.getReviewerComment(),
                request.getCreatedAt(),
                request.getReviewedAt()
        );
    }

}

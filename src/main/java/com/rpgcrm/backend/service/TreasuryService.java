package com.rpgcrm.backend.service;

import com.rpgcrm.backend.dto.CreateTreasuryRequest;
import com.rpgcrm.backend.dto.ReviewTreasuryRequest;
import com.rpgcrm.backend.dto.TreasuryRequestResponse;
import com.rpgcrm.backend.entity.Guild;
import com.rpgcrm.backend.entity.Hero;
import com.rpgcrm.backend.entity.TreasuryRequest;
import com.rpgcrm.backend.repository.GuildRepository;
import com.rpgcrm.backend.repository.HeroRepository;
import com.rpgcrm.backend.repository.TreasuryRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;


@Service
@RequiredArgsConstructor

public class TreasuryService {

    private final TreasuryRequestRepository treasuryRequestRepository;
    private final GuildRepository guildRepository;
    private final HeroRepository heroRepository;
    private static final BigDecimal CurrencyConverting = BigDecimal.valueOf(100);   //Change 100 to any value to change currency converting. (how much gold for 1 real currency)

    @Transactional
    public TreasuryRequestResponse createRequest(CreateTreasuryRequest dto){
        Guild guild = guildRepository.findById(dto.guildId())
                .orElseThrow(() -> new IllegalArgumentException("Guild was not found with corresponding ID: " + dto.guildId()));

        Hero requestedBy = heroRepository.findById(dto.requestedByHeroId())
                .orElseThrow(() -> new IllegalArgumentException(("Couldn't find which hero requested with ID: " + dto.requestedByHeroId())));

        BigDecimal calculatedCurrency = BigDecimal.valueOf(dto.goldCost())
                .divide(CurrencyConverting, 2, RoundingMode.HALF_UP);


        TreasuryRequest request = TreasuryRequest.builder()
                .guild(guild)
                .requestedByHero((requestedBy))
                .title(dto.title())
                .description(dto.description())
                .goldCost(dto.goldCost())
                .realBudgetEstimate(calculatedCurrency)
                .status("PENDING")
                .build();

        return TreasuryRequestResponse.fromEntity(treasuryRequestRepository.save(request));
    }

    @Transactional
    public TreasuryRequestResponse reviewRequest(Long requestId, ReviewTreasuryRequest dto){
        TreasuryRequest request = treasuryRequestRepository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Treasury request not found " + requestId));

        if (!"PENDING".equals(request.getStatus())) {
            throw new IllegalArgumentException("Request has already been reviewed");
        }

        Hero reviewer = heroRepository.findById(dto.reviewerHeroId())
                .orElseThrow(() -> new IllegalArgumentException("Reviewer hero not found with such ID: " + dto.reviewerHeroId()));

        String decision = dto.decision().toUpperCase();
        if (!"APPROVED".equals(decision) && !"REJECTED".equals(decision)){
            throw new IllegalArgumentException("Decision must be APPROVED or REJECTED");
        }

        if("APPROVED".equals(decision))
        {
            Guild guild = request.getGuild();
            if (guild.getTreasuryGold() < request.getGoldCost()){
                throw new IllegalArgumentException("Insufficient treasury gold. Available: " + guild.getTreasuryGold());
            }
            guild.setTreasuryGold(guild.getTreasuryGold() - request.getGoldCost());
        }

        request.setReviewedByHero(reviewer);
        request.setStatus(decision);
        request.setReviewerComment(dto.comment());
        request.setReviewedAt(Instant.now());
        request.setResolvedAt(Instant.now());

        return TreasuryRequestResponse.fromEntity(treasuryRequestRepository.save(request));
    }

    @Transactional(readOnly = true)
    public List<TreasuryRequestResponse> getGuildRequests(Long guildId){
        return treasuryRequestRepository.findAllByGuildIdOrderByCreatedAtDesc(guildId).stream()
                .map(TreasuryRequestResponse::fromEntity)
                .toList();
    }
}

package com.rpgcrm.backend.dto;

import com.rpgcrm.backend.entity.Quest;
import java.time.Instant;

public record QuestResponse(
        Long id,
        Long departmentId,
        String assignedHeroUsername,
        Long bossId,
        String title,
        String difficulty,
        Integer xpReward,
        Integer baseDamage,
        String status,
        Instant dueDate
) {
    public static QuestResponse fromEntity(Quest quest){
        return new QuestResponse(
                quest.getId(),
                quest.getDepartment().getId(),
                quest.getHero() != null? quest.getHero().getUsername() : null,
                quest.getBoss() != null? quest.getBoss().getId() : null,
                quest.getTitle(),
                quest.getDifficulty(),
                quest.getXpReward(),
                quest.getBaseDamage(),
                quest.getStatus(),
                quest.getDueDate()
        );
    }
}

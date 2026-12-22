package com.rpgcrm.backend.dto;

import com.rpgcrm.backend.entity.Boss;
import java.time.Instant;

public record BossResponse(
   Long id,
   Long organizationId,
   Long guildId,
   Long departmentId,
   String name,
   String description,
   Integer maxHp,
   Integer currentHp,
   Integer rewardGold,
   String status,
   Instant deadline

) {
    public static BossResponse fromEntity(Boss boss){
        return new BossResponse(
                boss.getId(),
                boss.getOrganization().getId(),
                boss.getGuild() != null? boss.getGuild().getId() : null,
                boss.getDepartment() != null? boss.getDepartment().getId() : null,
                boss.getName(),
                boss.getDescription(),
                boss.getMaxHp(),
                boss.getCurrentHp(),
                boss.getRewardGold(),
                boss.getStatus(),
                boss.getDeadline()
        );
    }
}

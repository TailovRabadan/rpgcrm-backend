package com.rpgcrm.backend.dto;

import com.rpgcrm.backend.entity.Guild;

public record GuildResponse(Long id, Long organizationId,
                            String name, String city, Integer treasuryGold) {
    public static GuildResponse fromEntity(Guild guild){
        return new GuildResponse(
            guild.getId(),
            guild.getOrganization().getId(),
            guild.getName(),
            guild.getCity(),
            guild.getTreasuryGold()
        );
    }
}

package com.rpgcrm.backend.dto;

import com.rpgcrm.backend.entity.Hero;
import com.rpgcrm.backend.entity.Role;

import java.util.Set;
import java.util.stream.Collectors;

public record HeroResponse(
        Long id,
        String username,
        String email,
        String guildName,
        String departmentName,
        String characterClassCode,
        String idleAnimationKey,
        Integer currentLevel,
        Integer gold,
        Set<String> roles
) {
    public static HeroResponse fromEntity(Hero hero){
        return new HeroResponse(
                hero.getId(),
                hero.getUsername(),
                hero.getEmail(),
                hero.getGuild().getName(),
                hero.getDepartment() != null ? hero.getDepartment().getName() : null,
                hero.getCharacterClass().getCode(),
                hero.getCharacterClass().getIdleAnimationKey(),
                hero.getCurrentLevel(),
                hero.getGold(),
                hero.getRoles().stream()
                        .map(Role::getName)
                        .collect(Collectors.toSet())


        );
    }

}

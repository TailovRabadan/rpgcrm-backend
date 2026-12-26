package com.rpgcrm.backend.dto;

public record AuthResponse(
        String token,
        String tokenType,
        HeroResponse hero
) { }

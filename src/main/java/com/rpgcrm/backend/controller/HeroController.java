package com.rpgcrm.backend.controller;

import com.rpgcrm.backend.dto.HeroResponse;
import com.rpgcrm.backend.dto.RegisterHeroRequest;
import com.rpgcrm.backend.service.HeroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/heroes")
@RequiredArgsConstructor

public class HeroController {
    private final HeroService heroService;

    @PostMapping("/register")
    public ResponseEntity<HeroResponse> registerHero(@Valid @RequestBody RegisterHeroRequest request){
        HeroResponse response = heroService.registerHero(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/guild/{guildId}/leaderboard")
    public ResponseEntity<List<HeroResponse>> getGuildLeaderboard(@PathVariable Long guildId){
        return ResponseEntity.ok(heroService.getGuildLeaderboard(guildId));
    }
}

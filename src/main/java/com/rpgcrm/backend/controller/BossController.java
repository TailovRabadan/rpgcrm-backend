package com.rpgcrm.backend.controller;

import com.rpgcrm.backend.dto.BossResponse;
import com.rpgcrm.backend.dto.CreateBossRequest;
import com.rpgcrm.backend.service.BossService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/bosses")
@RequiredArgsConstructor

public class BossController {

    private final BossService bossService;

    @PostMapping
    public ResponseEntity<BossResponse> summonBoss(@Valid @RequestBody CreateBossRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(bossService.summonBoss(request));
    }

    @GetMapping("/guild/{guildId}")
    public ResponseEntity<List<BossResponse>> getActiveGuildBosses (@PathVariable Long guildId){
        return ResponseEntity.ok(bossService.getActiveGuildBosses(guildId));
    }

}

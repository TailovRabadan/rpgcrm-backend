package com.rpgcrm.backend.controller;

import com.rpgcrm.backend.dto.CreateTreasuryRequest;
import com.rpgcrm.backend.dto.ReviewTreasuryRequest;
import com.rpgcrm.backend.dto.TreasuryRequestResponse;
import com.rpgcrm.backend.service.TreasuryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/treasury-requests")
@RequiredArgsConstructor
public class TreasuryController {

    private final TreasuryService treasuryService;

    @PostMapping
    public ResponseEntity<TreasuryRequestResponse> createRequest(@Valid @RequestBody CreateTreasuryRequest dto){
        return  ResponseEntity.status(HttpStatus.CREATED).body(treasuryService.createRequest(dto));
    }

    @PatchMapping("/{requestId}/review")
    public ResponseEntity<TreasuryRequestResponse> reviewRequest(
            @PathVariable Long requestId,
            @Valid @RequestBody ReviewTreasuryRequest dto
    ){
        return ResponseEntity.ok(treasuryService.reviewRequest(requestId, dto));
    }

    @GetMapping("/guild/{guildId}")
    public ResponseEntity<List<TreasuryRequestResponse>> getGuildRequests (@PathVariable Long guildId){
        return ResponseEntity.ok(treasuryService.getGuildRequests(guildId));
    }


}

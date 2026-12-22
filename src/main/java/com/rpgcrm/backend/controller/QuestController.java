package com.rpgcrm.backend.controller;

import com.rpgcrm.backend.dto.CreateQuestRequest;
import com.rpgcrm.backend.dto.QuestResponse;
import com.rpgcrm.backend.service.QuestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/quests")
@RequiredArgsConstructor

public class QuestController {

    private final QuestService questService;

    @PostMapping
    public ResponseEntity<QuestResponse> createQuest(@Valid @RequestBody CreateQuestRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(questService.createQuest(request));
    }

    @PatchMapping("/{questId}/assign")
    public ResponseEntity<QuestResponse> assignQuest(
            @PathVariable Long questId,
            @RequestParam Long heroId
    ){
        return  ResponseEntity.ok(questService.assignQuest(questId, heroId));
    }

    @PatchMapping("/{questId}/complete")
    public ResponseEntity<QuestResponse> completeQuest(@PathVariable Long questId){
        return ResponseEntity.ok(questService.completeQuest(questId));
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<QuestResponse>> getDepartmentQuests(@PathVariable Long departmentId){
        return ResponseEntity.ok(questService.getDepartmentQuests(departmentId));
    }


}

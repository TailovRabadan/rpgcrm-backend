package com.rpgcrm.backend.service;

import com.rpgcrm.backend.dto.CreateQuestRequest;
import com.rpgcrm.backend.dto.QuestResponse;
import com.rpgcrm.backend.entity.*;
import com.rpgcrm.backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor

public class QuestService {

    private final QuestRepository questRepository;
    private final DepartmentRepository departmentRepository;
    private final HeroRepository heroRepository;
    private final BossRepository bossRepository;
    private final ClientRepository clientRepository;

    @Transactional
    public QuestResponse createQuest(CreateQuestRequest request){
        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new IllegalArgumentException("Can't find department with such ID:" + request.departmentId()));

        Boss boss = null;
        if (request.bossId() != null){
            boss = bossRepository.findById(request.bossId())
                    .orElseThrow(() -> new IllegalArgumentException("Can't find boss with such ID: " + request.bossId()));
        }

        Client client = null;
        if (request.clientId() != null){
            client = clientRepository.findById(request.clientId())
                    .orElseThrow(() -> new IllegalArgumentException("Can't find client with such ID: " + request.clientId()));
        }

        Quest quest = Quest.builder()
                .department(department)
                .boss(boss)
                .client(client)
                .title(request.title())
                .description((request.description()))
                .difficulty(request.difficulty())
                .xpReward(request.xpReward())
                .baseDamage(request.baseDamage())
                .status(("OPEN"))
                .dueDate(request.dueDate())
                .build();

        return QuestResponse.fromEntity((questRepository.save(quest)));
    }

    @Transactional
    public QuestResponse assignQuest(Long questId, Long heroId) {
        Quest quest = questRepository.findById(questId)
                .orElseThrow(() -> new IllegalArgumentException("Can't find quest with ID: " + questId));
        if(!("OPEN".equals(quest.getStatus()))) {
            throw new IllegalArgumentException("Quest already taken or completed");
        }

        Hero hero = heroRepository.findById(heroId)
                .orElseThrow(() -> new IllegalArgumentException("Couldn't find hero with ID: " + heroId));
        quest.setHero(hero);
        quest.setStatus("IN_PROGRESS");

        return QuestResponse.fromEntity(questRepository.save(quest));
    }

    @Transactional
            public QuestResponse completeQuest(Long questId) {
        Quest quest = questRepository.findById(questId)
                .orElseThrow(() -> new IllegalArgumentException("Quest doesn't exist with ID: " + questId));

        if ("COMPLETED".equals(quest.getStatus())) {
            throw new IllegalArgumentException("Quest is already finished (ID: " + questId + ")");
        }
        if (quest.getHero() == null) {
            throw new IllegalArgumentException("Cannot find the hero assigned to quest");

        }

        quest.setStatus("COMPLETED");

        Hero hero = quest.getHero();
        if (quest.getXpReward() > 0) {
            int levelsGained = Math.max(1, quest.getXpReward()/100);
            hero.setCurrentLevel(hero.getCurrentLevel() + levelsGained);
        }

        Boss boss = quest.getBoss();
        if(boss != null && "ACTIVE".equals(boss.getStatus()) && quest.getBaseDamage() > 0){
            int newHp = Math.max(0, boss.getCurrentHp() - quest.getBaseDamage());
            boss.setCurrentHp(newHp);

            if (newHp == 0) {
                boss.setStatus("DEFEATED");
                Guild targetGuild = boss.getGuild() != null ? boss.getGuild() : quest.getDepartment().getGuild();
                if (targetGuild != null && boss.getRewardGold() > 0){
                    targetGuild.setTreasuryGold(targetGuild.getTreasuryGold() + boss.getRewardGold());

                }
            }
        }
        return QuestResponse.fromEntity(questRepository.save(quest));
    }

    @Transactional(readOnly = true)
    public List<QuestResponse> getDepartmentQuests(Long departmentId){
        return  questRepository.findAllByDepartmentId(departmentId).stream()
                .map(QuestResponse::fromEntity)
                .toList();
    }
}

package com.rpgcrm.backend.service;

import com.rpgcrm.backend.dto.BossResponse;
import com.rpgcrm.backend.dto.CreateBossRequest;
import com.rpgcrm.backend.entity.Boss;
import com.rpgcrm.backend.entity.Department;
import com.rpgcrm.backend.entity.Guild;
import com.rpgcrm.backend.entity.Organization;
import com.rpgcrm.backend.repository.BossRepository;
import com.rpgcrm.backend.repository.DepartmentRepository;
import com.rpgcrm.backend.repository.GuildRepository;
import com.rpgcrm.backend.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor

public class BossService {

    private final BossRepository bossRepository;
    private final OrganizationRepository organizationRepository;
    private final GuildRepository guildRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public BossResponse summonBoss(CreateBossRequest request){
        Organization org = organizationRepository.findById(request.organizationId())
                .orElseThrow(() -> new IllegalArgumentException("Organization not fould with ID:" + request.organizationId()));

        Guild guild = null;
        if (request.guildId() != null){
            guild = guildRepository.findById(request.guildId())
                    .orElseThrow(() -> new IllegalArgumentException("Guild was not found with ID:" + request.guildId()));
        }

        Department department = null;
        if (request.departmentId() != null){
            department = departmentRepository.findById(request.departmentId())
                    .orElseThrow(() -> new IllegalArgumentException(("Department was not found with such ID: " + request.departmentId())));
        }

        Boss boss = Boss.builder()
                .organization(org)
                .guild(guild)
                .department(department)
                .name(request.name())
                .description(request.description())
                .maxHp(request.maxHp())
                .currentHp(request.maxHp())
                .rewardGold(request.rewardGold())
                .status("ACTIVE")
                .deadline(request.deadline())
                .build();

        return BossResponse.fromEntity((bossRepository.save(boss)));

    }

    @Transactional(readOnly = true)
    public List<BossResponse> getActivaeGuildBosses(Long guildId){
        return bossRepository.findAllByGuildIdAndStatus(guildId, "ACTIVE").stream()
                .map(BossResponse::fromEntity)
                .toList();
    }
}

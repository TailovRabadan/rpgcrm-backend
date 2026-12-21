package com.rpgcrm.backend.service;

import com.rpgcrm.backend.dto.CreateDepartmentRequest;
import com.rpgcrm.backend.dto.CreateGuildRequest;
import com.rpgcrm.backend.dto.CreateOrganizationRequest;
import com.rpgcrm.backend.entity.Department;
import com.rpgcrm.backend.entity.Guild;
import com.rpgcrm.backend.entity.Organization;
import com.rpgcrm.backend.repository.DepartmentRepository;
import com.rpgcrm.backend.repository.GuildRepository;
import com.rpgcrm.backend.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor

public class OrganizationService {
    private final OrganizationRepository organizationRepository;
    private final GuildRepository guildRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public Organization createOrganization(CreateOrganizationRequest request){
        Organization org = Organization.builder()
                .name(request.name())
                .build();
        return organizationRepository.save(org);
    }

    @Transactional
    public Guild createGuild(CreateGuildRequest request){
        Organization org = organizationRepository.findById(request.organizationId())
                .orElseThrow(() -> new IllegalArgumentException("Organization not found with id: " + request.organizationId()));
        Guild guild = Guild.builder()
                .organization(org)
                .name(request.name())
                .city(request.city())
                .build();
        return guildRepository.save(guild);
    }

    @Transactional
    public Department createDepartment(CreateDepartmentRequest request){
        Guild guild = guildRepository.findById(request.guildId())
                .orElseThrow(() -> new IllegalArgumentException("Could not find guild by id: " + request.guildId()));
        Department department = Department.builder()
                .guild(guild)
                .name(request.name())
                .departmentType(request.departmentType().toUpperCase())
                .build();
        return departmentRepository.save(department);
    }

}

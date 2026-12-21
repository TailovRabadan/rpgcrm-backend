package com.rpgcrm.backend.dto;

import com.rpgcrm.backend.entity.Organization;

public record OrganizationResponse(Long id, String name) {
    public static OrganizationResponse fromEntity(Organization org){
        return new OrganizationResponse(org.getId(), org.getName());
    }
}


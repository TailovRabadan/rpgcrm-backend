package com.rpgcrm.backend.dto;

import com.rpgcrm.backend.entity.Department;

public record DepartmentResponse(Long id, Long guildId, String name, String departmentType) {
    public static DepartmentResponse fromEntity(Department dept){
        return new DepartmentResponse(
                dept.getId(),
                dept.getGuild().getId(),
                dept.getName(),
                dept.getDepartmentType()
        );
    }
}

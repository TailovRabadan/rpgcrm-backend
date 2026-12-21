package com.rpgcrm.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateGuildRequest(
        @NotNull(message = "Organization ID is required")
        Long organizationId,

        @NotBlank(message = "Guild (branch) name is required")
        @Size(max = 100)
        String name,

        @Size(max = 100)
        String city
){}

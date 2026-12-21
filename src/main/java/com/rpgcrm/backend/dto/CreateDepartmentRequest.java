package com.rpgcrm.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateDepartmentRequest(
   @NotNull(message = "Guild ID is required")
   Long guildId,

   @NotBlank(message = "Department name is required")
   @Size (max = 100)
   String name,

   @NotBlank
   String departmentType
) {}

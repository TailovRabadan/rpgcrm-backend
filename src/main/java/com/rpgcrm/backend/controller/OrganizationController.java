package com.rpgcrm.backend.controller;

import com.rpgcrm.backend.dto.*;
import com.rpgcrm.backend.service.OrganizationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor

public class OrganizationController {

    private final OrganizationService organizationService;

    @PostMapping("/organizations")
    public ResponseEntity<OrganizationResponse> createdOrganization(@Valid @RequestBody CreateOrganizationRequest request){
        var org = organizationService.createOrganization(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(OrganizationResponse.fromEntity(org));
    }
    @PostMapping("/guilds")
    public ResponseEntity<GuildResponse> createGuild(@Valid @RequestBody CreateGuildRequest request){
        var guild = organizationService.createGuild(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(GuildResponse.fromEntity(guild));
    }

    @PostMapping("/departments")
    public ResponseEntity<DepartmentResponse> createDepartment(@Valid @RequestBody CreateDepartmentRequest request){
        var dept = organizationService.createDepartment(request);
        return  ResponseEntity.status(HttpStatus.CREATED).body(DepartmentResponse.fromEntity(dept));
    }


}

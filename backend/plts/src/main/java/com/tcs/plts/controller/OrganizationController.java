package com.tcs.plts.controller;

import com.tcs.plts.dto.ApiResponse;
import com.tcs.plts.dto.AuthResponse;
import com.tcs.plts.dto.OrgRegistrationDto;
import com.tcs.plts.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/organizations")
public class OrganizationController {

    private final OrganizationService orgService;

    public OrganizationController(OrganizationService orgService) {
        this.orgService = orgService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> registerOrganization(@Valid @RequestBody OrgRegistrationDto dto) {
        AuthResponse response = orgService.registerOrganization(dto);
        return ResponseEntity.ok(ApiResponse.ok(response, "Organization registered and workspace created successfully"));
    }
}

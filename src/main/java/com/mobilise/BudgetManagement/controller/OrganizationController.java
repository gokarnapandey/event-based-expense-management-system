package com.mobilise.BudgetManagement.controller;

import com.mobilise.BudgetManagement.dto.OrgReqDto;
import com.mobilise.BudgetManagement.dto.OrgResDto;
import com.mobilise.BudgetManagement.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService organizationService;

    // Create Organization
    @PostMapping
    public ResponseEntity<OrgResDto> createOrganization(@RequestBody OrgReqDto orgReqDto) {
        OrgResDto response = organizationService.createOrganization(orgReqDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Update Organization
    @PutMapping("/{organizationId}")
    public ResponseEntity<OrgResDto> updateOrganization(
            @PathVariable Long organizationId,
            @RequestBody OrgReqDto orgReqDto) {
        return ResponseEntity.ok(
                organizationService.updateOrganization(organizationId, orgReqDto)
        );
    }

    // Get Organization by Id
    @GetMapping("/{organizationId}")
    public ResponseEntity<OrgResDto> getOrganizationById(@PathVariable Long organizationId) {
        return ResponseEntity.ok(
                organizationService.getOrganizationById(organizationId)
        );
    }

    // Get Organization by Code
    @GetMapping("/code/{code}")
    public ResponseEntity<OrgResDto> getOrganizationByCode(@PathVariable String code) {
        return ResponseEntity.ok(
                organizationService.getOrganizationByCode(code)
        );
    }

    // Get All Organizations
    @GetMapping
    public ResponseEntity<List<OrgResDto>> getAllOrganizations() {

        return ResponseEntity.ok(
                organizationService.getAllOrganizations()
        );
    }

    // Deactivate Organization
    @PatchMapping("/{organizationId}/deactivate")
    public ResponseEntity<Boolean> deactivateOrganization(@PathVariable Long organizationId) {

        return ResponseEntity.ok(
                organizationService.deactivateOrganization(organizationId)
        );
    }

    // Activate Organization
    @PatchMapping("/{organizationId}/activate")
    public ResponseEntity<Boolean> activateOrganization(@PathVariable Long organizationId) {

        return ResponseEntity.ok(
                organizationService.activateOrganization(organizationId)
        );
    }

    // Delete Organization
    @DeleteMapping("/{organizationId}")
    public ResponseEntity<Boolean> deleteOrganization(@PathVariable Long organizationId) {
        return ResponseEntity.ok(organizationService.deleteOrganization(organizationId));
    }
}
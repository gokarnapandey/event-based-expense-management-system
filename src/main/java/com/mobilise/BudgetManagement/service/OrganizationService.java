package com.mobilise.BudgetManagement.service;

import com.mobilise.BudgetManagement.dto.OrgReqDto;
import com.mobilise.BudgetManagement.dto.OrgResDto;

import java.util.List;


public interface OrganizationService {

    OrgResDto createOrganization(OrgReqDto orgReqDto);

    OrgResDto updateOrganization(Long organizationId, OrgReqDto orgReqDto);

    OrgResDto getOrganizationById(Long organizationId);

    OrgResDto getOrganizationByCode(String code);

    List<OrgResDto> getAllOrganizations();

    Boolean deactivateOrganization(Long organizationId);

    Boolean activateOrganization(Long organizationId);

    Boolean deleteOrganization(Long organizationId);
}

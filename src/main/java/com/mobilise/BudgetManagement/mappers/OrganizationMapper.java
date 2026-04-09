package com.mobilise.BudgetManagement.mappers;


import com.mobilise.BudgetManagement.dto.OrgReqDto;
import com.mobilise.BudgetManagement.dto.OrgResDto;
import com.mobilise.BudgetManagement.entities.Organization;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrganizationMapper {
    OrgResDto toDto(Organization organization);
    Organization toEntity(OrgReqDto orgReqDto);
}

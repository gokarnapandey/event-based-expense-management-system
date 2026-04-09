package com.mobilise.BudgetManagement.serviceImpl;

import com.mobilise.BudgetManagement.dto.OrgReqDto;
import com.mobilise.BudgetManagement.dto.OrgResDto;
import com.mobilise.BudgetManagement.entities.Organization;
import com.mobilise.BudgetManagement.entities.OrganizationSequence;
import com.mobilise.BudgetManagement.mappers.OrganizationMapper;
import com.mobilise.BudgetManagement.repository.OrganizationRepository;
import com.mobilise.BudgetManagement.repository.OrganizationSequenceRepository;
import com.mobilise.BudgetManagement.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final OrganizationMapper organizationMapper;
    private final OrganizationSequenceRepository organizationSequenceRepository;

    @Override
    @Transactional
    public OrgResDto createOrganization(OrgReqDto orgReqDto) {

        Organization organization = organizationMapper.toEntity(orgReqDto);

        String code = organizationCodeGenerator(organizationSequenceRepository);

        organization.setCode(code);
        organization.setStatus(true);

        Organization savedOrganization = organizationRepository.save(organization);

        return organizationMapper.toDto(savedOrganization);
    }

    @Override
    @Transactional
    public OrgResDto updateOrganization(Long organizationId, OrgReqDto orgReqDto) {

        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found with id: " + organizationId));

        organization.setName(orgReqDto.getName());
        organization.setEmail(orgReqDto.getEmail());
        organization.setMobileNumber(orgReqDto.getMobileNumber());
        organization.setAddress(orgReqDto.getAddress());

        Organization updatedOrganization = organizationRepository.save(organization);

        return organizationMapper.toDto(updatedOrganization);
    }

    @Override
    public OrgResDto getOrganizationById(Long organizationId) {

        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found with id: " + organizationId));

        return organizationMapper.toDto(organization);
    }

    @Override
    public OrgResDto getOrganizationByCode(String code) {

        Organization organization = organizationRepository.findByCode(code)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found with code: " + code));

        return organizationMapper.toDto(organization);
    }

    @Override
    public List<OrgResDto> getAllOrganizations() {

        return organizationRepository.findAll()
                .stream()
                .map(organizationMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public Boolean deactivateOrganization(Long organizationId) {

        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found with id: " + organizationId));

        if (!organization.getStatus()) {
            throw new RuntimeException("Organization is already deactivated");
        }

        organization.setStatus(false);

        organizationRepository.save(organization);

        return true;
    }

    @Override
    @Transactional
    public Boolean activateOrganization(Long organizationId) {

        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found with id: " + organizationId));

        if (organization.getStatus()) {
            throw new RuntimeException("Organization is already active");
        }

        organization.setStatus(true);

        organizationRepository.save(organization);

        return true;
    }

    @Override
    @Transactional
    public Boolean deleteOrganization(Long organizationId) {

        Organization organization = organizationRepository.findById(organizationId)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found with id: " + organizationId));

        if (organization.getStatus()) {
            throw new RuntimeException("Active organization cannot be deleted. Deactivate first.");
        }

        organizationRepository.delete(organization);

        return true;
    }


    private String organizationCodeGenerator(OrganizationSequenceRepository orgSequenceRepository) {

        String today = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        OrganizationSequence sequence = orgSequenceRepository
                .findByDateForUpdate(today)
                .orElseGet(() -> {
                    OrganizationSequence newSeq = new OrganizationSequence();
                    newSeq.setRegistrationDate(today);
                    newSeq.setCounter(0);
                    return newSeq;
                });

        int nextCounter = sequence.getCounter() + 1;
        sequence.setCounter(nextCounter);

        orgSequenceRepository.save(sequence);

        return "ORG-" + today + "-" + String.format("%03d", nextCounter);
    }
}

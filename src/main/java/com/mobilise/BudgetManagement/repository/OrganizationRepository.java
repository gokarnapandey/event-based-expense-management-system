package com.mobilise.BudgetManagement.repository;

import com.mobilise.BudgetManagement.entities.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    Optional<Organization> getOrganizationByCode(String orgId);

    Optional<Organization> findByCode(String code);
}

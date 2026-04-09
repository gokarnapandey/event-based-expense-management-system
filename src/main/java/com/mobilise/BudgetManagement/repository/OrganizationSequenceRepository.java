package com.mobilise.BudgetManagement.repository;

import com.mobilise.BudgetManagement.entities.OrganizationSequence;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrganizationSequenceRepository extends JpaRepository<OrganizationSequence, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT org FROM OrganizationSequence org WHERE org.registrationDate = :date")
    Optional<OrganizationSequence> findByDateForUpdate(@Param("date") String date);
}

package com.mobilise.BudgetManagement.repository;

import com.mobilise.BudgetManagement.entities.EventSequence;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EventSequenceRepository extends JpaRepository<EventSequence, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT e FROM EventSequence e WHERE e.eventDate = :date")
    Optional<EventSequence> findByDateForUpdate(@Param("date") String date);
}

package com.mobilise.BudgetManagement.repository;

import com.mobilise.BudgetManagement.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    @Query("SELECT e FROM Event e WHERE e.status = :status")
    List<Event> findAllByStatus(@Param("status") boolean status);

    Optional<Event> findByEventId(String eventId);
    List<Event> findAllByStatus(Boolean status);
}

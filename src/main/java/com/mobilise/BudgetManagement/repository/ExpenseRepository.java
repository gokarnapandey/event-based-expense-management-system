package com.mobilise.BudgetManagement.repository;

import com.mobilise.BudgetManagement.entities.Event;
import com.mobilise.BudgetManagement.entities.Expense;
import com.mobilise.BudgetManagement.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findAllByEventId(Long eventId);

    List<Expense> findAllByUserId(Long userId);

    List<Expense> findByEventIdAndUserEmpId(Long eventId, String userId);
}

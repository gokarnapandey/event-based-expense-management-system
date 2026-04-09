package com.mobilise.BudgetManagement.repository;

import com.mobilise.BudgetManagement.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmpId(String empId);

    boolean existsByEmpId(String empId);
}

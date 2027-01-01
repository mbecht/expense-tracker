package com.example.expense_tracker.budget;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepository extends JpaRepository<Budget, Long> {
    @EntityGraph(attributePaths = "category")
    Budget findByCategoryIdAndMonth(Long categoryId, LocalDate month);
    boolean existsByCategoryId(Long categoryId);
}
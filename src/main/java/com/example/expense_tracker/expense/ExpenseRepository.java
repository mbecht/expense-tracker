package com.example.expense_tracker.expense;

import java.util.List;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    @EntityGraph(attributePaths = "category")
    List<Expense> findByCategoryIdOrderByDateDesc(Long categoryId);
    @EntityGraph(attributePaths = "category")
    List<Expense> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);
    @EntityGraph(attributePaths = "category")
    List<Expense> findByCategoryIdAndDateBetweenOrderByDateDesc(Long categoryId, LocalDate start, LocalDate end);
    @EntityGraph(attributePaths = "category")
    List<Expense> findAllByOrderByDateDesc();
    boolean existsByCategoryId(Long categoryId);
}

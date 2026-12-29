package com.example.expense_tracker.expense;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseResponse(
    Long id,
    BigDecimal amount,
    String description,
    LocalDate date,
    Long categoryId,
    String categoryName
) {
}
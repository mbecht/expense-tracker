package com.example.expense_tracker.budget;

import java.math.BigDecimal;
import java.time.YearMonth;

public record BudgetResponse(
    Long id,
    Long categoryId,
    String categoryName,
    YearMonth month,
    BigDecimal limit
) {
}
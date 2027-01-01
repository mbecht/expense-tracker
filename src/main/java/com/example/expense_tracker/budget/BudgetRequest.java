package com.example.expense_tracker.budget;

import java.math.BigDecimal;
import java.time.YearMonth;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BudgetRequest(
    @NotNull Long categoryId, 
    @NotNull YearMonth month, 
    @NotNull @Positive @Digits(integer = 10, fraction = 2) BigDecimal limit
) {}

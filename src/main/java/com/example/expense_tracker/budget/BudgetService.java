package com.example.expense_tracker.budget;

import java.time.LocalDate;
import java.time.YearMonth;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.expense_tracker.category.CategoryRepository;
import com.example.expense_tracker.common.ResourceNotFoundException;

@Service
public class BudgetService {
    
    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;

    public BudgetService(BudgetRepository budgetRepository, CategoryRepository categoryRepository) {
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
    }

    @Transactional
    public BudgetResponse create(BudgetRequest budgetRequest) {
        LocalDate month = budgetRequest.month().atDay(1);
        
        var category = categoryRepository.findById(budgetRequest.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category " + budgetRequest.categoryId() + " was not found."));
        
        Budget budget = budgetRepository.findByCategoryIdAndMonth(category.getId(), month);
        if (budget != null) {
            // update budget if it already exists
            budget.setLimitAmount(budgetRequest.limit());
        } else {
            // create new budget if it doesn't exist
            budget = new Budget(category, month, budgetRequest.limit());
        }

        var savedBudget = budgetRepository.save(budget);
        return toResponse(savedBudget);
    }

    private BudgetResponse toResponse(Budget budget) {
        return new BudgetResponse(
            budget.getId(),
            budget.getCategory().getId(),
            budget.getCategory().getName(),
            YearMonth.from(budget.getMonth()),
            budget.getLimitAmount()
        );
    }
}

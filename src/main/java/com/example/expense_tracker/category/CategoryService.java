package com.example.expense_tracker.category;

import com.example.expense_tracker.common.ResourceConflictException;
import com.example.expense_tracker.common.ResourceNotFoundException;
import com.example.expense_tracker.expense.ExpenseRepository;
import com.example.expense_tracker.budget.BudgetRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    
    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final BudgetRepository budgetRepository;

    public CategoryService(CategoryRepository categoryRepository, ExpenseRepository expenseRepository, BudgetRepository budgetRepository) {
        this.categoryRepository = categoryRepository;
        this.expenseRepository = expenseRepository;
        this.budgetRepository = budgetRepository;
    }

    public CategoryResponse create(CategoryRequest categoryRequest) {
        if (categoryRepository.existsByNameIgnoreCase(categoryRequest.name())) {
            throw new ResourceConflictException("Category with the same name already exists.");
        }
        Category category = new Category(categoryRequest.name());
        Category saved = categoryRepository.save(category);
        return toResponse(saved);
    }

    public List<CategoryResponse> list() {
        return categoryRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    private CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName());
    }

    public void delete(Long id) {
        if (expenseRepository.existsByCategoryId(id)) {
            throw new ResourceConflictException("Cannot delete category with associated expenses.");
        }
        if (budgetRepository.existsByCategoryId(id)) {
            // Blocked so budgets are never removed without the user knowing about it. This is to prevent accidental loss of budget data.
            throw new ResourceConflictException("Cannot delete category with associated budgets.");
        }
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category " + id + " was not found.");
        }
        categoryRepository.deleteById(id);
    }
}

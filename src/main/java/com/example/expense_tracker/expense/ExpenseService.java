package com.example.expense_tracker.expense;

import java.util.List;
import java.time.YearMonth;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.expense_tracker.category.Category;
import com.example.expense_tracker.category.CategoryRepository;
import com.example.expense_tracker.common.ResourceNotFoundException;

@Service
public class ExpenseService {
    
    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository expenseRepository, CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
    }

    public ExpenseResponse create(ExpenseRequest expenseRequest) {
        var category = findCategory(expenseRequest.categoryId());
        var expense = new Expense(expenseRequest.amount(), expenseRequest.description(), expenseRequest.date(), category);
        var savedExpense = expenseRepository.save(expense);
        return toResponse(savedExpense);
    }

    @Transactional(readOnly = true)
    public ExpenseResponse getById(Long id) {
        var expense = findExpense(id);
        return toResponse(expense);
    }

    @Transactional(readOnly = true)
    public List<ExpenseResponse> list(Long categoryId, YearMonth month) {
        if (month != null && categoryId != null) {
            var start = month.atDay(1);
            var end = month.atEndOfMonth();
            return expenseRepository.findByCategoryIdAndDateBetweenOrderByDateDesc(categoryId, start, end).stream()
                .map(this::toResponse)
                .toList();
        } else if (month != null) {
            var start = month.atDay(1);
            var end = month.atEndOfMonth();
            return expenseRepository.findByDateBetweenOrderByDateDesc(start, end).stream()
                .map(this::toResponse)
                .toList();
        } else if (categoryId != null) {
            return expenseRepository.findByCategoryIdOrderByDateDesc(categoryId).stream()
                .map(this::toResponse)
                .toList();
        } else {
            return expenseRepository.findAllByOrderByDateDesc().stream()
                .map(this::toResponse)
                .toList();
        }
    }

    @Transactional
    public ExpenseResponse update(Long id, ExpenseRequest expenseRequest) {
        var expense = findExpense(id);
        var category = findCategory(expenseRequest.categoryId());
        expense.setAmount(expenseRequest.amount());
        expense.setDescription(expenseRequest.description());
        expense.setDate(expenseRequest.date());
        expense.setCategory(category);
        var updatedExpense = expenseRepository.save(expense);
        return toResponse(updatedExpense);
    }

    private ExpenseResponse toResponse(Expense expense) {
        return new ExpenseResponse(
                expense.getId(),
                expense.getAmount(),
                expense.getDescription(),
                expense.getDate(),
                expense.getCategory().getId(),
                expense.getCategory().getName()
        );
    }

    private Expense findExpense(Long id) {
        return expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense " + id + " was not found."));
    }

    private Category findCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category " + id + " was not found."));
    }

    public void delete(Long id) {
        if (!expenseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Expense " + id + " was not found.");
        }
        expenseRepository.deleteById(id);
    }
}

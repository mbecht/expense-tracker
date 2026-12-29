package com.example.expense_tracker.category;

import com.example.expense_tracker.expense.ExpenseRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    
    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository, ExpenseRepository expenseRepository) {
        this.categoryRepository = categoryRepository;
        this.expenseRepository = expenseRepository;
    }

    public CategoryResponse create(CategoryRequest categoryRequest) {
        if (categoryRepository.existsByNameIgnoreCase(categoryRequest.name())) {
            throw new IllegalStateException("Category with the same name already exists.");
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
            throw new IllegalStateException("Cannot delete category with associated expenses.");
        }
        if (!categoryRepository.existsById(id)) {
            throw new IllegalArgumentException("Category with the given ID does not exist.");
        }
        categoryRepository.deleteById(id);
    }
}

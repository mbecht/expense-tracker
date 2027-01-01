package com.example.expense_tracker.budget;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.expense_tracker.category.Category;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(uniqueConstraints = 
    @UniqueConstraint(columnNames = {"category_id", "month"}))
public class Budget {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false)
    private LocalDate month;
    
    @Column(nullable = false, precision = 12, scale = 2,
        check = @CheckConstraint(constraint = "limit_amount > 0"))
    private BigDecimal limitAmount;

    // Constructors
    public Budget() {}

    public Budget(Category category, LocalDate month, BigDecimal limitAmount) {
        this.category = category;
        this.month = month.withDayOfMonth(1); // Ensure only the first day of the month is stored
        this.limitAmount = limitAmount;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public Category getCategory() {
        return category;
    }

    public LocalDate getMonth() {
        return month;
    }

    public BigDecimal getLimitAmount() {
        return limitAmount;
    }

    // Setters
    public void setCategory(Category category) {
        this.category = category;
    }

    public void setMonth(LocalDate month) {
        this.month = month.withDayOfMonth(1); // Ensure only the first day of the month is stored
    }

    public void setLimitAmount(BigDecimal limitAmount) {
        this.limitAmount = limitAmount;
    }
}

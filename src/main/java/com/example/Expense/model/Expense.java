package com.example.Expense.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private ExpenseCategory expenseCategory;
    private BigDecimal amount;
    private String description;
    @CreationTimestamp
    private LocalDate expenseCreatedDate;
    @UpdateTimestamp
    private LocalDate expenseUpdatedDate;
}

package com.example.Expense.model;

import com.example.Expense.enums.ExpenseCategoryName;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name="expense_categories")
public class ExpenseCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private ExpenseCategoryName expenseCategoryName;
    @Column(columnDefinition = "TEXT")
    private String description;
    @OneToMany(mappedBy = "expenseCategory")
    List<Expense> expenses;
}

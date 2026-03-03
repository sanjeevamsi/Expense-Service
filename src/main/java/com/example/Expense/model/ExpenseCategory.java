package com.example.Expense.model;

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
    @Column(name="name")
    private String expenseCategoryName;
    @Column(columnDefinition = "TEXT")
    private String description;
    @OneToMany(mappedBy = "expenseCategory")
    List<Expense> expenses;
}

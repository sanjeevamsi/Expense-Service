package com.example.Expense.repo;

import com.example.Expense.dto.CategoryBreakDownDTO;
import com.example.Expense.model.ExpenseCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseCategoryRepo extends JpaRepository<ExpenseCategory, Long> {



}

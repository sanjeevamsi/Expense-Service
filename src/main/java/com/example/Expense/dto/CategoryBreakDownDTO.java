package com.example.Expense.dto;

import com.example.Expense.enums.ExpenseCategoryName;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CategoryBreakDownDTO {
    private BigDecimal amount;
    private ExpenseCategoryName name;

    public CategoryBreakDownDTO(BigDecimal amount, ExpenseCategoryName name) {
        this.amount = amount;
        this.name = name;
    }
}

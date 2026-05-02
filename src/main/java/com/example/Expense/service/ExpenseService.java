package com.example.Expense.service;

import com.example.Expense.dto.CategoryBreakDownDTO;
import com.example.Expense.dto.ExpenseDTO;
import com.example.Expense.model.Expense;
import com.example.Expense.model.ExpenseCategory;
import com.example.Expense.repo.ExpenseCategoryRepo;
import com.example.Expense.repository.ExpenseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepo expenseRepo;
    @Autowired
    private ExpenseCategoryRepo expenseCategoryRepo;

    public void addExpense(ExpenseDTO dto, String userId) {
        Long userIDFromGateway = Long.parseLong(userId);
        Expense expense = new Expense();
        expense.setUserId(userIDFromGateway);
        expense.setExpenseCreatedDate(LocalDate.now());
        mapDTOToExpense(dto, expense);
        expenseRepo.save(expense);
    }

    public void mapDTOToExpense(ExpenseDTO dto, Expense expense) {
        expense.setAmount(dto.getAmount());
        expense.setDescription(dto.getDescription());
        ExpenseCategory category = expenseCategoryRepo.findById(dto.getCategoryID())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        expense.setExpenseCategory(category);
        expenseRepo.save(expense);
    }

    public void updateExpense(Long id, ExpenseDTO expenseDTO, String userId) {
        //fetch the existing expense
        Long userIDFromGateway = Long.parseLong(userId);
        Expense expense = expenseRepo.findByIdAndUserId(id, userIDFromGateway)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
        expense.setExpenseUpdatedDate(LocalDate.now());
        mapDTOToExpense(expenseDTO, expense);
        expenseRepo.save(expense);
    }

    public void deleteExpense(Long id, String userId) {
        //get the expense and delete it
        Long userIDFromGateway = Long.parseLong(userId);
        Expense expense = expenseRepo.findByIdAndUserId(id, userIDFromGateway)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
        expenseRepo.delete(expense);
    }

    public Optional<Expense> getAllExpense(String userId, String startDate, String endDate) {
        Long userIDFromGateway = Long.parseLong(userId);
        LocalDate start = startDate != null ? LocalDate.parse(startDate) : LocalDate.now().minusMonths(1);
        LocalDate end = endDate != null ? LocalDate.parse(endDate) : LocalDate.now();
        return expenseRepo.findByUserIdAndExpenseCreatedDateBetween(userIDFromGateway, start, end);
    }

    public BigDecimal getExpensesInAMonth(String userId, int month, Integer year) {
        Long userIDFromGateway = Long.parseLong(userId);
        return expenseRepo.findTotalExpenseOfAMonthByUserIdAndByMonthAndYear(userIDFromGateway, month, year);
    }

    public BigDecimal getGivenWeeklyExpenses(String userId, String weekStart, String weekEnd) {
        LocalDate start = weekStart != null
                ? LocalDate.parse(weekStart) : LocalDate.now()
                                                        .minusWeeks(1)
                                                        .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate end = weekEnd != null ? LocalDate.parse(weekEnd) : LocalDate.now().minusWeeks(1).with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        Long userIDFromGateway = Long.parseLong(userId);
        return expenseRepo.findTotalExpenseOfAWeekByUserId(userIDFromGateway, start, end);
    }

    public List<CategoryBreakDownDTO> getCategoryBreakdown(String userId, int month, Integer year) {
        Long userIDFromGateway = Long.parseLong(userId);
        int targetYear = (year == null) ? LocalDate.now().getYear() : year;
        List<CategoryBreakDownDTO> results =  expenseRepo.findCategoryBreakdownByUserId(userIDFromGateway, month, targetYear);
        return (results != null) ? results : Collections.emptyList();
    }
}

package com.example.Expense.controller;

import com.example.Expense.dto.CategoryBreakDownDTO;
import com.example.Expense.dto.ExpenseDTO;
import com.example.Expense.model.Expense;
import com.example.Expense.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    //add expense
    @PostMapping("/expense")
    public ResponseEntity<String> addExpense(@RequestBody ExpenseDTO expenseDTO, @RequestHeader("X-User-Id") String userId) {
        expenseService.addExpense(expenseDTO, userId);
        return new ResponseEntity<>("Expense added successfully", HttpStatus.CREATED);
    }

    @PutMapping("/expense/{id}")
    public ResponseEntity<String> updateExpense(@PathVariable Long id, @RequestBody ExpenseDTO expenseDTO, @RequestHeader("X-User-Id") String userId) {
        expenseService.updateExpense(id, expenseDTO, userId);
        return new ResponseEntity<>("Expense updated successfully", HttpStatus.OK);
    }

    @DeleteMapping("/expense/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id, @RequestHeader("X-User-Id") String userId) {
        expenseService.deleteExpense(id, userId);
        return new ResponseEntity<>("Expense deleted successfully", HttpStatus.OK);
    }

    @GetMapping("/expenses")
    public Optional<Expense> getAllExpense(@RequestHeader("X-User-Id") String userId, @RequestParam(required = false) String startDate, @RequestParam(required = false) String endDate) {
        return expenseService.getAllExpense(userId, startDate, endDate);
    }

    @GetMapping("/allexpenses")
    public BigDecimal getTotalExpensesInAMonth(@RequestHeader("X-User-Id") String userId, @RequestParam int month, @RequestParam Integer year) {
        return expenseService.getExpensesInAMonth(userId, month,year);
    }

    @GetMapping("/getWeekExpenses")
    public BigDecimal getTotalWeeklyExpense(@RequestHeader("X-User-Id") String userId, @RequestParam(required=false) String weekStart, @RequestParam(required=false) String weekEnd) {
        return expenseService.getGivenWeeklyExpenses(userId, weekStart, weekEnd);
    }

    @GetMapping("/healthCheck")
    public String checkHealth() {
        return "Expense Service is up and running!";
    }

    @GetMapping("/categoryBreakDown")
    public List<CategoryBreakDownDTO> getCategoryBreakdown(@RequestHeader("X-User-Id") String userId, @RequestParam int month, @RequestParam(required=false) Integer year) {
        return expenseService.getCategoryBreakdown(userId, month, year);
    }
}

package com.example.Expense.repository;

import com.example.Expense.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface ExpenseRepo extends JpaRepository<Expense, Long> {

    Optional<Expense> findByIdAndUserId(Long id, Long userIDFromGateway);

    Optional<Expense> findByUserIdAndExpenseCreatedDateBetween(Long userIDFromGateway, LocalDate start, LocalDate end);

    @Query("SELECT COALESCE(SUM(e.amount),0) FROM Expense e WHERE e.userId = :userId AND MONTH(e.expenseCreatedDate) = :month AND YEAR(e.expenseCreatedDate) = :year")
    BigDecimal findTotalExpenseOfAMonthByUserIdAndByMonthAndYear(Long userId, int month, Integer year);
}

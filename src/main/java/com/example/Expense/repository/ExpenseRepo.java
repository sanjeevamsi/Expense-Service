package com.example.Expense.repository;

import com.example.Expense.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface ExpenseRepo extends JpaRepository<Expense, Long> {

    Optional<Expense> findByIdAndUserId(Long id, Long userIDFromGateway);

    Optional<Expense> findByUserIdAndExpenseCreatedDateBetween(Long userIDFromGateway, LocalDate start, LocalDate end);
}

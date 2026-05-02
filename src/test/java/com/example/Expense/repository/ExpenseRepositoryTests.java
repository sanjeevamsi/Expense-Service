package com.example.Expense.repository;

import com.example.Expense.enums.ExpenseCategoryName;
import com.example.Expense.model.Expense;
import com.example.Expense.model.ExpenseCategory;
import com.example.Expense.repo.ExpenseCategoryRepo;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.math.BigDecimal;

@DataJpaTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
public class ExpenseRepositoryTests {

    @Autowired
    private ExpenseRepo expenseRepo;
    @Autowired
    private ExpenseCategoryRepo expenseRepoCategory;

    @Test
    public void ExpenseRepo_Save_ReturnsSavedExpense() {

        ExpenseCategoryName expenseCategoryEnum = ExpenseCategoryName.MISCELLANEOUS;

        ExpenseCategory expenseCategory = new ExpenseCategory();
        expenseCategory.setExpenseCategoryName(expenseCategoryEnum);
        expenseCategory.setDescription("Interest related expenses");

        //Act
        ExpenseCategory savedExpenseCategory = expenseRepoCategory.save(expenseCategory);

        //Arrange
        Expense expense = new Expense();
        expense.setUserId(1L);
        expense.setAmount(BigDecimal.valueOf(100.00));
        expense.setDescription("Test Interest Expense");
        expense.setExpenseCategory(savedExpenseCategory);

        //Act
        Expense savedExpense = expenseRepo.save(expense);

        //Assert
        Assertions.assertThat(savedExpense).isNotNull();
        Assertions.assertThat(savedExpense.getId()).isGreaterThan(0);

    }

    @Test
    public void ExpenseRepo_UpdateExpense_ReturnsUpdatedExpense() {

        ExpenseCategoryName expenseCategoryEnum = ExpenseCategoryName.MISCELLANEOUS;

        ExpenseCategory expenseCategory = new ExpenseCategory();
        expenseCategory.setExpenseCategoryName(expenseCategoryEnum);
        expenseCategory.setDescription("Interest related expenses");

        //Act
        ExpenseCategory savedExpenseCategory = expenseRepoCategory.save(expenseCategory);

        //Arrange
        Expense expense = new Expense();
        expense.setUserId(1L);
        expense.setAmount(BigDecimal.valueOf(100.00));
        expense.setDescription("Test Interest Expense");
        expense.setExpenseCategory(savedExpenseCategory);

        Expense savedExpense = expenseRepo.save(expense);

        Expense updatedExpense = expenseRepo.findById(savedExpense.getId()).orElseThrow(() -> new RuntimeException("Expense not found"));

        updatedExpense.setAmount(BigDecimal.valueOf(150.00));

        Expense savedUpdatedExpense = expenseRepo.save(updatedExpense);

        //Assert
        Assertions.assertThat(savedUpdatedExpense).isNotNull();
        Assertions.assertThat(savedUpdatedExpense.getId()).isGreaterThan(0);

    }

    @Test
    public void ExpenseRepo_DeleteExpense_ReturnsExpenseNotNull() {

        ExpenseCategoryName expenseCategoryEnum = ExpenseCategoryName.MISCELLANEOUS;

        ExpenseCategory expenseCategory = new ExpenseCategory();
        expenseCategory.setExpenseCategoryName(expenseCategoryEnum);
        expenseCategory.setDescription("Interest related expenses");

        //Act
        ExpenseCategory savedExpenseCategory = expenseRepoCategory.save(expenseCategory);

        //Arrange
        Expense expense = new Expense();
        expense.setUserId(1L);
        expense.setAmount(BigDecimal.valueOf(100.00));
        expense.setDescription("Test Interest Expense");
        expense.setExpenseCategory(savedExpenseCategory);

        Expense savedExpense = expenseRepo.save(expense);

        expenseRepo.deleteById(savedExpense.getId());

        //now check if the expense is deleted or not
        Expense DeletedExpense = expenseRepo.findById(savedExpense.getId()).orElse(null);
        //Assert
        Assertions.assertThat(DeletedExpense).isNull();

    }
}

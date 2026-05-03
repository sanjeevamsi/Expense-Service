package com.example.Expense.service;


import com.example.Expense.dto.ExpenseDTO;
import com.example.Expense.enums.ExpenseCategoryName;
import com.example.Expense.model.Expense;
import com.example.Expense.model.ExpenseCategory;
import com.example.Expense.repo.ExpenseCategoryRepo;
import com.example.Expense.repository.ExpenseRepo;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExpenseServiceTests {

    @Mock
    private ExpenseRepo expenseRepo;
    @Mock
    private ExpenseCategoryRepo expenseCategoryRepo;
    @InjectMocks
    private ExpenseService expenseService;

    @Test
    public void ExpenseService_AddExpense_ShouldAddExpense() {

        ExpenseCategoryName expenseCategoryEnum = ExpenseCategoryName.MISCELLANEOUS;
        ExpenseCategory expenseCategory = new ExpenseCategory();
        expenseCategory.setId(1L);
        expenseCategory.setExpenseCategoryName(expenseCategoryEnum);
        expenseCategory.setDescription("Interest related expenses");


        ExpenseDTO expenseDTO = new ExpenseDTO();
        expenseDTO.setAmount(BigDecimal.valueOf(100));
        expenseDTO.setDescription("Test Expense");
        expenseDTO.setCategoryID(1L);

        when(expenseCategoryRepo.findById(1L)).thenReturn(Optional.of(expenseCategory));

        when(expenseRepo.save(any(Expense.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        expenseService.addExpense(expenseDTO, "1");

        ArgumentCaptor<Expense> captor = ArgumentCaptor.forClass(Expense.class);

        verify(expenseRepo).save(captor.capture());

        Expense savedExpense = captor.getValue();

        Assertions.assertThat(savedExpense).isNotNull();
    }

    @Test
    public void ExpenseService_AddExpense_ShouldThrowException_WhenCategoryNotFound() {

        ExpenseDTO expenseDTO = new ExpenseDTO();
        expenseDTO.setAmount(BigDecimal.valueOf(100));
        expenseDTO.setDescription("Test Expense");
        expenseDTO.setCategoryID(1L);

        when(expenseCategoryRepo.findById(1L)).thenReturn(Optional.empty());

        Assertions.assertThatThrownBy(() ->
                        expenseService.addExpense(expenseDTO, "1"))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Category not found");

        verify(expenseRepo, never()).save(any());
    }

    @Test
    public void ExpenseService_UpdateExpense_ShouldUpdateExpense() {

        ExpenseCategory category = new ExpenseCategory();
        category.setId(1L);

        Expense existing = new Expense();
        existing.setId(1L);
        existing.setUserId(1L);
        existing.setAmount(BigDecimal.valueOf(50));
        existing.setDescription("Old");

        ExpenseDTO dto = new ExpenseDTO();
        dto.setAmount(BigDecimal.valueOf(100));
        dto.setDescription("New");
        dto.setCategoryID(1L);

        when(expenseRepo.findByIdAndUserId(1L, 1L))
                .thenReturn(Optional.of(existing));

        when(expenseCategoryRepo.findById(1L))
                .thenReturn(Optional.of(category));

        when(expenseRepo.save(any()))
                .thenAnswer(inv -> inv.getArgument(0));

        expenseService.updateExpense(1L, dto, "1");

        ArgumentCaptor<Expense> captor = ArgumentCaptor.forClass(Expense.class);
        verify(expenseRepo).save(captor.capture());

        Expense updated = captor.getValue();

        Assertions.assertThat(updated.getAmount()).isEqualTo(BigDecimal.valueOf(100));
        Assertions.assertThat(updated.getDescription()).isEqualTo("New");
    }

    @Test
    public void ExpenseService_UpdateExpense_ShouldThrowException_WhenExpenseNotFound() {

        ExpenseCategoryName expenseCategoryEnum = ExpenseCategoryName.MISCELLANEOUS;
        ExpenseCategory expenseCategory = new ExpenseCategory();
        expenseCategory.setId(1L);
        expenseCategory.setExpenseCategoryName(expenseCategoryEnum);
        expenseCategory.setDescription("Interest related expenses");

        ExpenseDTO expenseDTO = new ExpenseDTO();
        expenseDTO.setAmount(BigDecimal.valueOf(100));
        expenseDTO.setDescription("Test Expense");
        expenseDTO.setCategoryID(1L);

        when(expenseRepo.findByIdAndUserId(1L, 1L)).thenReturn(Optional.empty());

        Assertions.assertThatThrownBy(() -> expenseService.updateExpense(1L, expenseDTO, "1"))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Expense not found");

        verify(expenseRepo, never()).save(any());

    }

    @Test
    public void ExpenseService_DeleteExpense_ShouldDeleteExpense() {

        ExpenseCategoryName expenseCategoryEnum = ExpenseCategoryName.MISCELLANEOUS;
        ExpenseCategory expenseCategory = new ExpenseCategory();
        expenseCategory.setId(1L);
        expenseCategory.setExpenseCategoryName(expenseCategoryEnum);
        expenseCategory.setDescription("Interest related expenses");

        Expense existingExpense = new Expense();
        existingExpense.setId(1L);
        existingExpense.setUserId(1L);
        existingExpense.setExpenseCategory(expenseCategory);
        existingExpense.setAmount(BigDecimal.valueOf(50));
        existingExpense.setDescription("Old Description");

        when(expenseRepo.findByIdAndUserId(1L, 1L)).thenReturn(Optional.of(existingExpense));

        expenseService.deleteExpense(1L,"1");

        ArgumentCaptor<Expense> captor = ArgumentCaptor.forClass(Expense.class);

        verify(expenseRepo).delete(captor.capture());

        Expense deletedExpense = captor.getValue();

        Assertions.assertThat(deletedExpense.getId()).isEqualTo(1L);
    }

    @Test
    public void ExpenseService_DeleteExpense_ShouldThrowException_WhenExpenseNotFound() {

        when(expenseRepo.findByIdAndUserId(1L, 1L)).thenReturn(Optional.empty());

        Assertions.assertThatThrownBy(() -> expenseService.deleteExpense(1L,"1"))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Expense not found");

        verify(expenseRepo, never()).delete(any());
    }

}

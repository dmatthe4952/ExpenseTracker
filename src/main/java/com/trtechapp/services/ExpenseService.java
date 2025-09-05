package com.trtechapp.services;

import com.trtechapp.model.Expense;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface ExpenseService {
    List<Expense> getAllUserExpenses(Long userId);

    List<Expense> getExpenseByDay(String date, Long userId);
    List<Expense> getExpenseByCategoryAndMonth(
        String category, String month, Long userId);
    List<String> getAllExpenseCategories(Long userId);
    Optional<Expense> getExpenseById(int id, Long userId);
    Expense addExpense(Expense expense, Long userId);
    boolean updateExpense(Expense expense, Long userId);
    boolean deleteExpense(int id, Long userId);

}

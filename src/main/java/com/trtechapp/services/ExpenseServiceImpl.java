package com.trtechapp.services;

import com.trtechapp.model.AppUser;
import com.trtechapp.model.Expense;
import com.trtechapp.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseServiceImpl implements ExpenseService{

    private final ExpenseRepository expenseRepository;
    private final UserService userService;

    ExpenseServiceImpl(ExpenseRepository expenseRepository, UserService userService){
        this.expenseRepository = expenseRepository;
        this.userService = userService;
    }

    @Override
    public List<Expense> getAllUserExpenses(Long userId){
        return expenseRepository.findByUserIdOrderByDateDesc(userId);
    }

    @Override
    public List<Expense> getExpenseByDay(String date, Long userId) {
        return expenseRepository.findByUserIdOrderByDateDesc(userId)
                .stream().filter( expense->expense.getDate().equalsIgnoreCase(date))
                .toList();
    }

    @Override
    public List<Expense> getExpenseByCategoryAndMonth(String category, String month, Long userId) {
        return expenseRepository.findByUserIdOrderByDateDesc(userId).stream()
                .filter(expense-> expense.getCategory().equalsIgnoreCase(category)
                        && expense.getDate().startsWith(month)).toList();
    }

    @Override
    public List<String> getAllExpenseCategories(Long userId) {
        return expenseRepository.findByUserIdOrderByDateDesc(userId).stream().map(Expense::getCategory).distinct().toList();
    }

    @Override
    public Optional<Expense> getExpenseById(int id, Long userId){
        return expenseRepository.findByIdAndUserId(id, userId);
    }

    @Override
    public Expense addExpense(Expense expense, Long userId) {
        AppUser user = userService.findById(userId);
        expense.setUser(user);
        return expenseRepository.save(expense);
    }

    @Override
    public boolean updateExpense(Expense updatedExpense, Long userId) {
        AppUser user = userService.findById(userId);
        updatedExpense.setUser(user);
        if (!expenseRepository.findByIdAndUserId(updatedExpense.getId(), userId).isEmpty()){
            expenseRepository.save(updatedExpense);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteExpense(int id, Long userId) {
        if (expenseRepository.findByIdAndUserId(id, userId).isPresent()) {
            expenseRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

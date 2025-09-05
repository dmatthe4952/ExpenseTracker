package com.trtechapp.controller;

import com.trtechapp.model.AppUser;
import com.trtechapp.model.Expense;
import com.trtechapp.services.ExpenseService;
import com.trtechapp.services.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ExpenseController {

    private final ExpenseService expenseService;
    private final UserService userService;

    public ExpenseController(ExpenseService expenseService, UserService userService) {
        this.expenseService = expenseService;
        this.userService = userService;
    }
    
    @GetMapping("/expenses/categories")
    public ResponseEntity<List<String>> getAllCategories(Authentication authentication){
        String username = authentication.getName();
        AppUser user = userService.findByUsername(username);

        List<String> categories = expenseService.getAllExpenseCategories(user.getId());
        if (categories.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/expenses/day/{date}")
    public ResponseEntity<List<Expense>> getExpensesByDay(@PathVariable String date, Authentication authentication){
        String username = authentication.getName();
        AppUser user = userService.findByUsername(username);

        List<Expense> expenses = expenseService.getExpenseByDay(date, user.getId());
        if (expenses.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }
        return new ResponseEntity<>(expenses, HttpStatus.OK);

    }

    @GetMapping("/expenses/category/{category}/month")
    public ResponseEntity<List<Expense>> getExpensesByCategoryAndMonth(
            @PathVariable String category, @RequestParam String month, Authentication authentication){
        String username = authentication.getName();
        AppUser user = userService.findByUsername(username);

        List<Expense> expenses = expenseService.getExpenseByCategoryAndMonth(category, month, user.getId());
        if (expenses.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }
        return new ResponseEntity<>(expenses, HttpStatus.OK);
    }

    @GetMapping("/expenses/{id}")
    public ResponseEntity<Optional<Expense>> getExpenseById(@PathVariable int id, Authentication authentication){
        String username = authentication.getName();
        AppUser user = userService.findByUsername(username);

        Optional<Expense> existingExpense = expenseService.getExpenseById(id, user.getId());
        if (existingExpense.isPresent()) {
            return new ResponseEntity<>(existingExpense, HttpStatus.OK);
        } else {
            return ResponseEntity.status(NOT_FOUND).body(null);
        }
    }

    @GetMapping("/expenses")
    public ResponseEntity<List<Expense>> getUserExpenses(Authentication authentication){
        String username = authentication.getName();
        AppUser user = userService.findByUsername(username);
        List<Expense> expenseList = expenseService.getAllUserExpenses(user.getId());
        if (expenseList != null) {
            return new ResponseEntity<>(expenseList, HttpStatus.OK);
        } else {
            return ResponseEntity.status(NOT_FOUND).body(null);
        }
    }


    @PostMapping("/expenses")
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense, Authentication authentication){
        String username = authentication.getName();
        AppUser user = userService.findByUsername(username);

        Expense newExpense = expenseService.addExpense(expense, user.getId());
        return new ResponseEntity<>(newExpense,HttpStatus.OK);
    }

    @PutMapping("/expenses")
    public  ResponseEntity<String> updateExpense(@RequestBody Expense expense, Authentication authentication){
        String username = authentication.getName();
        AppUser user = userService.findByUsername(username);

        if(expenseService.updateExpense(expense, user.getId())){
            return new ResponseEntity<>("Update Successful", HttpStatus.OK);
        }
        return new ResponseEntity<>("Update Failed", HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @DeleteMapping("expenses/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Integer id, Authentication authentication){
        String username = authentication.getName();
        AppUser user = userService.findByUsername(username);

        if(expenseService.deleteExpense(id, user.getId())){
            return new ResponseEntity<>("Delete Successful", HttpStatus.OK);
        }
        return new ResponseEntity<>("Unable to delete expense", HttpStatus.NOT_IMPLEMENTED);
    }

}

package com.akash.expensetracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.akash.expensetracker.model.Expense;
import com.akash.expensetracker.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping
    public Expense addExpense(@Valid @RequestBody Expense expense) {

        System.out.println(expense.getTitle());
        System.out.println(expense.getAmount());
        System.out.println(expense.getCategory());
        System.out.println(expense.getDate());

        return expenseService.addExpense(expense);
    }
    
    @GetMapping
    public List<Expense> getAllExpense(
            @RequestParam(required = false) String category) {

        if (category == null) {
            return expenseService.getAllExpense();
        }

        return expenseService.getExpenseByCategory(category);
    }
    
    @GetMapping("/total")
    public double getTotalExpense(
            @RequestParam(required = false) String category) {

        if (category == null) {
            return expenseService.getTotalExpense();
        }

        return expenseService.getTotalExpenseByCategory(category);
    }
    
    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable int id) {
    	
    	return expenseService.deleteExpense(id);
    }
    	
    }
   




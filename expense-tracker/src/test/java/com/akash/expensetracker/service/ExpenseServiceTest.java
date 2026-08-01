package com.akash.expensetracker.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.akash.expensetracker.model.Expense;

public class ExpenseServiceTest {

    @Test
    void testAddExpense() {

        ExpenseService service = new ExpenseService();

        Expense expense = new Expense();

        expense.setTitle("Lunch");
        expense.setAmount(250);
        expense.setCategory("Food");
        expense.setDate(LocalDate.now());

        Expense saved = service.addExpense(expense);

        assertEquals("Lunch", saved.getTitle());
        assertEquals(250, saved.getAmount());
        assertEquals(1, saved.getId());
    }
    
    @Test
    void testGetAllExpense() {

        ExpenseService service = new ExpenseService();

        Expense expense = new Expense();

        expense.setTitle("Movie");
        expense.setAmount(400);
        expense.setCategory("Entertainment");
        expense.setDate(LocalDate.now());

        service.addExpense(expense);

        assertEquals(1, service.getAllExpense().size());
    }
    
    @Test
    void testGetExpenseByCategory() {

        ExpenseService service = new ExpenseService();

        Expense e1 = new Expense();
        e1.setTitle("Lunch");
        e1.setAmount(250);
        e1.setCategory("Food");
        e1.setDate(LocalDate.now());

        Expense e2 = new Expense();
        e2.setTitle("Movie");
        e2.setAmount(400);
        e2.setCategory("Entertainment");
        e2.setDate(LocalDate.now());

        service.addExpense(e1);
        service.addExpense(e2);

        assertEquals(1, service.getExpenseByCategory("Food").size());
    }
    
    @Test
    void testGetTotalExpense() {

        ExpenseService service = new ExpenseService();

        Expense e1 = new Expense();
        e1.setTitle("Lunch");
        e1.setAmount(250);
        e1.setCategory("Food");
        e1.setDate(LocalDate.now());

        Expense e2 = new Expense();
        e2.setTitle("Movie");
        e2.setAmount(400);
        e2.setCategory("Entertainment");
        e2.setDate(LocalDate.now());

        service.addExpense(e1);
        service.addExpense(e2);

        assertEquals(650, service.getTotalExpense());
    }
    
    @Test
    void testGetTotalExpenseByCategory() {

        ExpenseService service = new ExpenseService();

        Expense expense = new Expense();

        expense.setTitle("Lunch");
        expense.setAmount(250);
        expense.setCategory("Food");
        expense.setDate(LocalDate.now());

        service.addExpense(expense);

        assertEquals(250, service.getTotalExpenseByCategory("Food"));
    }
    
    @Test
    void testDeleteExpense() {

        ExpenseService service = new ExpenseService();

        Expense expense = new Expense();

        expense.setTitle("Lunch");
        expense.setAmount(250);
        expense.setCategory("Food");
        expense.setDate(LocalDate.now());

        service.addExpense(expense);

        service.deleteExpense(1);

        assertEquals(0, service.getAllExpense().size());
    }

}
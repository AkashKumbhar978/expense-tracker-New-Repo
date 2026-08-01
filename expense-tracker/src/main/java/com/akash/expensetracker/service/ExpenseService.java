package com.akash.expensetracker.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale.Category;

import org.springframework.stereotype.Service;

import com.akash.expensetracker.model.Expense;

@Service
public class ExpenseService {
	
	private List<Expense>expenses = new ArrayList<>();
	
	private int nextid = 1;
	
	public Expense addExpense(Expense expense) {
		expense.setId(nextid++);
		expenses.add(expense);
		return expense;
	
	}
	
	public List<Expense> getAllExpense() {
		return expenses;
		
	}
	
	public List<Expense> getExpenseByCategory(String category) {

	    List<Expense> result = new ArrayList<>();

	    for (Expense expense : expenses) {

	        if (expense.getCategory().equalsIgnoreCase(category)) {
	            result.add(expense);
	        }

	    }

	    return result;
	}
	
	public double getTotalExpense() {
		double total = 0;
		for(Expense expense : expenses) {
			total += expense.getAmount();
		}
		return total;
	}
	
	public double getTotalExpenseByCategory(String category) {

	    double total = 0;

	    for (Expense expense : expenses) {

	        System.out.println(expense.getCategory());

	        if (expense.getCategory().equalsIgnoreCase(category)) {
	            System.out.println("Matched!");
	            total += expense.getAmount();
	        }

	    }

	    return total;
	}
	
	public String deleteExpense(int id) {

	    boolean removed = expenses.removeIf(expense -> expense.getId() == id);

	    if (removed) {
	        return "Expense Deleted Successfully";
	    }

	    return "Expense Not Found";
	}
	
}

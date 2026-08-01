package com.akash.expensetracker.model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class Expense {
	 private Integer id;

	    @NotBlank(message = "Title is required")
	    private String title;

	    @Positive(message = "Amount must be greater than 0")
	    private double amount;

	    @NotBlank(message = "Category is required")
	    private String category;

	    @NotNull(message = "Date is required")
	    private LocalDate date;


	public Expense() {
		
	}

	

	public Expense(Integer id, String title, double amount, String category, LocalDate date) {
		super();
		this.id = id;
		this.title = title;
		this.amount = amount;
		this.category = category;
		this.date = date;
	}



	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public double getAmount() {
		return amount;
	}


	public void setAmount(double amount) {
		this.amount = amount;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public LocalDate getDate() {
		return date;
	}


	public void setDate(LocalDate date) {
		this.date = date;
	}



	
	
}

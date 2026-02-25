package com.abgt.expensetracker.service;

import com.abgt.expensetracker.model.Expense;

import java.util.List;

public interface ExpenseService {

    Expense saveExpense(Expense expense);

    List<Expense> getAllExpenses();

    void deleteExpense(Long id);

    List<Expense> getByCategory(String category);
}
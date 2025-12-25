package com.ielan.services;

import com.ielan.entities.Category;
import com.ielan.entities.Expense;
import com.ielan.entities.User;
import com.ielan.repositories.CategoryRepository;
import com.ielan.repositories.ExpenseRepository;
import com.ielan.repositories.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          UserRepository userRepository,
                          CategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    // ✅ Create expense with user + category
    public Expense createExpense(Expense expense, Long userId, Long categoryId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        expense.setUser(user);
        expense.setCategory(category);
        return expenseRepository.save(expense);
    }

    // ✅ List all expenses
    public List<Expense> listAllExpenses() {
        return expenseRepository.findAll();
    }

    // ✅ List expenses by user
    public List<Expense> listExpenses(Long userId) {
        return expenseRepository.findByUserId(userId);
    }

    // ✅ Find expense by ID
    public Optional<Expense> findById(Long id) {
        return expenseRepository.findById(id);
    }

    // ✅ Delete expense
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
}

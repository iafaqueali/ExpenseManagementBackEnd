package com.ielan.controllers;

import com.ielan.entities.Expense;
import com.ielan.services.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000") // allow React dev server
@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    // ✅ Create a new expense (IDs come from JSON body)
    @PostMapping
    public ResponseEntity<Expense> create(@RequestBody Expense expense) {
        Long userId = (expense.getUser() != null && expense.getUser().getId() != null)
                ? expense.getUser().getId()
                : 2; // default userId
        Long categoryId = (expense.getCategory() != null) ? expense.getCategory().getId() : null;

        if (userId == null || categoryId == null) {
            return ResponseEntity.badRequest().build(); // fail fast if IDs missing
        }

        return ResponseEntity.ok(service.createExpense(expense, userId, categoryId));
    }

    // ✅ Get all expenses
    @GetMapping
    public ResponseEntity<List<Expense>> listAll() {
        return ResponseEntity.ok(service.listAllExpenses());
    }

    // ✅ Get expenses by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Expense>> listByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(service.listExpenses(userId));
    }

    // ✅ Get expense by ID
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getById(@PathVariable Long id) {
        return ResponseEntity.of(service.findById(id));
    }

    // ✅ Delete expense
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}

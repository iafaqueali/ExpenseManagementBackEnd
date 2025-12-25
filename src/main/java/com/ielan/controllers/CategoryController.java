package com.ielan.controllers;

import com.ielan.entities.Category;
import com.ielan.entities.User;
import com.ielan.repositories.CategoryRepository;
import com.ielan.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public CategoryController(CategoryRepository categoryRepository, UserRepository userRepository) {
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    // ✅ Create a new category (optionally linked to a user)
    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        // If frontend sends { "name": "Food", "user": { "id": 2 } }
        if (category.getUser() != null && category.getUser().getId() != null) {
            User user = userRepository.findById(category.getUser().getId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));
            category.setUser(user);
        }
        Category saved = categoryRepository.save(category);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all categories for a specific user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Category>> getCategoriesByUser(@PathVariable Long userId) {
        List<Category> categories = categoryRepository.findByUserId(userId);
        return ResponseEntity.ok(categories);
    }

    // ✅ Get all categories
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(categoryRepository.findAll());
    }
}

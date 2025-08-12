package com.Cybersoft.SpringBootJpaEx.controller;

import com.Cybersoft.SpringBootJpaEx.entity.Category;
import com.Cybersoft.SpringBootJpaEx.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public ResponseEntity<?> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(String name) {
        Category category = new Category();
        category.setName(name);
        boolean isAdded = categoryService.addCategory(category);
        if (isAdded) {
            return ResponseEntity.ok("Category added successfully");
        } else {
            return ResponseEntity.status(500).body("Failed to add category");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable long id, @RequestParam(required = false) String name) {
       Category updatedCategory = categoryService.updateCategory(name, id);
        if (updatedCategory != null) {
            return ResponseEntity.ok(updatedCategory);
        } else {
            return ResponseEntity.status(404).body("Category not found");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable long id) {
        boolean isDeleted = categoryService.deleteCategory(id);
        if (isDeleted) {
            return ResponseEntity.ok("Category deleted successfully");
        } else {
            return ResponseEntity.status(500).body("Failed to delete category");
        }
    }
}

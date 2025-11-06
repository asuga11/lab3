package com.example.lab3.controller;

import com.example.lab3.model.Category;
import com.example.lab3.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // Бүх ангиллуудыг авах
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    // Нэг ангиллыг ID-аар авах
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Short id) {
        return categoryService.getCategoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Шинэ ангилал нэмэх
    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        return ResponseEntity.ok(categoryService.createCategory(category));
    }

    // Ангилал шинэчлэх
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Short id, @RequestBody Category category) {
        return ResponseEntity.ok(categoryService.updateCategory(id, category));
    }

    // Ангилал устгах
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Short id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}

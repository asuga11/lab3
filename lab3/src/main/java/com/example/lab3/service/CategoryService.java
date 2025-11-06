package com.example.lab3.service;

import com.example.lab3.model.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<Category> getAllCategories();
    Optional<Category> getCategoryById(Short id);
    Category createCategory(Category category);
    Category updateCategory(Short id, Category category);
    void deleteCategory(Short id);
}

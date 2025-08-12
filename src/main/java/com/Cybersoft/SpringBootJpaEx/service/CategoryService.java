package com.Cybersoft.SpringBootJpaEx.service;

import com.Cybersoft.SpringBootJpaEx.entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    Category getCategoryByName(String name);
    List<Category> getAllCategories();
    boolean addCategory(Category category);
    Category updateCategory(String name, long id);
    boolean deleteCategory(long id);
}

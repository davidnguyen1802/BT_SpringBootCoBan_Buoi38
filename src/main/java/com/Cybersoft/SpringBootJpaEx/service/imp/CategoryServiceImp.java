package com.Cybersoft.SpringBootJpaEx.service.imp;

import com.Cybersoft.SpringBootJpaEx.entity.Category;
import com.Cybersoft.SpringBootJpaEx.repository.CategoryRepository;
import com.Cybersoft.SpringBootJpaEx.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImp implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category getCategoryByName(String name) {
        return categoryRepository.findByName(name).orElse(new Category());
    }
    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public boolean addCategory(Category category) {
        try {
            categoryRepository.save(category);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Category updateCategory(String name, long id) {
        return categoryRepository.findById(id)
                .map(existingCategory -> {
                    if (name != null) existingCategory.setName(name);
                    return categoryRepository.save(existingCategory);
                })
                .orElse(null);
    }

    @Override
    public boolean deleteCategory(long id) {
        try {
            categoryRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

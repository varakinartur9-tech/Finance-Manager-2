package com.example.demo.service;

import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category saveCategories(Category category) {
        return categoryRepository.save(category);
    }
    public Optional<Category> getCategoriesId(Long id) {
        return categoryRepository.findById(id);
    }
    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}

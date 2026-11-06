
package com.finwise.backend.service;

import com.finwise.backend.entity.Category;
import com.finwise.backend.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> findByUserId(UUID userId) {
        return categoryRepository.findByUserId(userId);
    }

    public List<Category> findAvailableCategories(UUID userId) {
        return categoryRepository.findByUserIdOrUserIdIsNull(userId);
    }

    public List<Category> findByUserIdAndCategoryType(
            UUID userId,
            String categoryType) {

        return categoryRepository.findByUserIdAndCategoryType(
                userId,
                categoryType
        );
    }

    public Optional<Category> findById(UUID id) {
        return categoryRepository.findById(id);
    }

    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    public boolean existsById(UUID id) {
        return categoryRepository.existsById(id);
    }
}

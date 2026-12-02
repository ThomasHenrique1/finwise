
package com.finwise.backend.controller;

import com.finwise.backend.entity.Category;
import com.finwise.backend.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<List<Category>> findByUser(
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                categoryService.findByUserId(userId)
        );
    }

    @GetMapping("/available")
    public ResponseEntity<List<Category>> findAvailableCategories(
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                categoryService.findAvailableCategories(userId)
        );
    }

    @GetMapping("/type/{categoryType}")
    public ResponseEntity<List<Category>> findByCategoryType(
            @PathVariable String categoryType,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return ResponseEntity.ok(
                categoryService.findByUserIdAndCategoryType(
                        userId,
                        categoryType
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> findById(
            @PathVariable UUID id,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        return categoryService.findByIdAndUserId(id, userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Category> create(
            @RequestBody Category category,
            @AuthenticationPrincipal Jwt jwt) {

        UUID userId = UUID.fromString(jwt.getSubject());

        category.setId(null);
        category.setUserId(userId);

        Category savedCategory = categoryService.save(category);

        return ResponseEntity.ok(savedCategory);
    }
}

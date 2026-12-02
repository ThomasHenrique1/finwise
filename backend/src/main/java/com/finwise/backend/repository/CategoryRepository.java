
package com.finwise.backend.repository;

import com.finwise.backend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

    List<Category> findByUserId(UUID userId);

    List<Category> findByUserIdOrUserIdIsNull(UUID userId);

    List<Category> findByUserIdAndCategoryType(UUID userId, String categoryType);

    Optional<Category> findByIdAndUserId(UUID id, UUID userId);
}

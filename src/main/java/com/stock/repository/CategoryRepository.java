package com.stock.repository;

import com.stock.model.Category;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

    @NotNull Page<Category> findAll(@NotNull Pageable pageable);

    Boolean existsByTitle(String title);

    @Query("SELECT c from Category c WHERE c.id=:id")
    Optional<Category>  getCategoryByStatus_PublishedAndId(@Param("id") Long id);

    void deleteAllByBuiltInFalse();
}

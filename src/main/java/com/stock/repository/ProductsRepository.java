package com.stock.repository;

import com.stock.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductsRepository extends JpaRepository<Products,Long> {
    Boolean existsByCategoryId(Long id);
}

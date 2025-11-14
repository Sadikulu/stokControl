package com.stock.repository;

import com.stock.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductsRepository extends JpaRepository<Products, Long> {

    Boolean existsByCategoryId(Long id);

    @Query("Select p from Products p where p.urunAdi= :name")
    Optional<Products> findByUrunAdi(@Param("name") String name);
}

package org.example.shop.domain.products.repository;

import org.example.shop.domain.products.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByProduct(String product);
}
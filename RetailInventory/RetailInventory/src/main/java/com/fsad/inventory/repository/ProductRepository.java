package com.fsad.inventory.repository;

import com.fsad.inventory.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * ProductRepository - FSAD SKILL-2
 * Extends JpaRepository → gives us full CRUD out of the box via Hibernate.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Custom query: find products with quantity = 0 (discontinued)
    List<Product> findByQuantity(Integer quantity);

    // Search by name (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);
}

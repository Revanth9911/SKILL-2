package com.fsad.inventory.service;

import com.fsad.inventory.entity.Product;
import com.fsad.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * ProductService - FSAD SKILL-2
 * Service layer containing all CRUD business logic using Hibernate via JPA.
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // ─── CREATE ──────────────────────────────────────────────────────
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // ─── READ (All) ───────────────────────────────────────────────────
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // ─── READ (By ID) ─────────────────────────────────────────────────
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // ─── UPDATE Price ─────────────────────────────────────────────────
    public Product updatePrice(Long id, BigDecimal newPrice) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        product.setPrice(newPrice);
        return productRepository.save(product);
    }

    // ─── UPDATE Quantity ──────────────────────────────────────────────
    public Product updateQuantity(Long id, Integer newQuantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        product.setQuantity(newQuantity);
        return productRepository.save(product);
    }

    // ─── UPDATE Full ──────────────────────────────────────────────────
    public Product updateProduct(Long id, Product updated) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        product.setName(updated.getName());
        product.setDescription(updated.getDescription());
        product.setPrice(updated.getPrice());
        product.setQuantity(updated.getQuantity());
        return productRepository.save(product);
    }

    // ─── DELETE ───────────────────────────────────────────────────────
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    // ─── SEARCH ───────────────────────────────────────────────────────
    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }
}

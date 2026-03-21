package com.fsad.inventory.controller;

import com.fsad.inventory.entity.Product;
import com.fsad.inventory.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * ProductController - FSAD SKILL-2
 * REST API for full Hibernate CRUD operations.
 * Base URL: http://localhost:8080/api/products
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productService;

    // ─── CREATE: POST /api/products ──────────────────────────────────
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product saved = productService.addProduct(product);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ─── READ ALL: GET /api/products ─────────────────────────────────
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // ─── READ BY ID: GET /api/products/{id} ──────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        Optional<Product> product = productService.getProductById(id);
        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Product not found with id: " + id));
    }

    // ─── UPDATE FULL: PUT /api/products/{id} ─────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id,
                                           @RequestBody Product product) {
        try {
            Product updated = productService.updateProduct(id, product);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ─── UPDATE PRICE: PATCH /api/products/{id}/price ────────────────
    @PatchMapping("/{id}/price")
    public ResponseEntity<?> updatePrice(@PathVariable Long id,
                                         @RequestBody Map<String, Object> body) {
        try {
            BigDecimal newPrice = new BigDecimal(body.get("price").toString());
            Product updated = productService.updatePrice(id, newPrice);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ─── UPDATE QUANTITY: PATCH /api/products/{id}/quantity ──────────
    @PatchMapping("/{id}/quantity")
    public ResponseEntity<?> updateQuantity(@PathVariable Long id,
                                            @RequestBody Map<String, Object> body) {
        try {
            Integer newQty = Integer.parseInt(body.get("quantity").toString());
            Product updated = productService.updateQuantity(id, newQty);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ─── DELETE: DELETE /api/products/{id} ───────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.ok(Map.of("message", "Product with id " + id + " deleted successfully."));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ─── SEARCH: GET /api/products/search?name=xxx ───────────────────
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String name) {
        return ResponseEntity.ok(productService.searchByName(name));
    }
}

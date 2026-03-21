package com.fsad.inventory.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Product Entity - FSAD SKILL-2 Hibernate CRUD
 *
 * ID Generation Strategies (as required by workbook):
 *   @GeneratedValue(strategy = GenerationType.AUTO)      → Hibernate picks strategy
 *   @GeneratedValue(strategy = GenerationType.IDENTITY)  → DB auto-increment
 *   @GeneratedValue(strategy = GenerationType.SEQUENCE)  → Uses DB sequence
 *
 * We use IDENTITY here (H2 auto-increment). Switch strategy to observe different PK values.
 */
@Entity
@Table(name = "products")
public class Product {

    // PRIMARY KEY with IDENTITY strategy (H2 auto-increment)
    // Change to AUTO or SEQUENCE to observe different PK generation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    // ─── Constructors ────────────────────────────────────────────────
    public Product() {}

    public Product(String name, String description, BigDecimal price, Integer quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    // ─── Getters & Setters ───────────────────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', price=" + price + ", qty=" + quantity + "}";
    }
}

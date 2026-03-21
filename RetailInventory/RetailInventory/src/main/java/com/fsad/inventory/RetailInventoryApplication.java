package com.fsad.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * RetailInventoryApplication - FSAD SKILL-2 Entry Point
 *
 * Hibernate CRUD Operations with H2 In-Memory Database
 * No MySQL installation required!
 *
 * Run: Right-click → Run As → Spring Boot App
 * Then open: http://localhost:8080/inventory
 */
@SpringBootApplication
public class RetailInventoryApplication {

    public static void main(String[] args) {
        SpringApplication.run(RetailInventoryApplication.class, args);
    }
}

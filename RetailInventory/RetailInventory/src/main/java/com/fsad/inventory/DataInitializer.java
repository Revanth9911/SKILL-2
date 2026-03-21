package com.fsad.inventory;

import com.fsad.inventory.entity.Product;
import com.fsad.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * DataInitializer - FSAD SKILL-2
 * Inserts multiple sample products into H2 DB on application startup.
 * This demonstrates the INSERT (CREATE) operation via Hibernate.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) {
        System.out.println("\n========================================");
        System.out.println(" FSAD SKILL-2: Hibernate CRUD Demo");
        System.out.println("========================================");

        // ─── INSERT Multiple Products ─────────────────────────────────
        Product p1 = new Product("Laptop Pro X",
                "15-inch high performance laptop with 16GB RAM",
                new BigDecimal("75999.00"), 25);

        Product p2 = new Product("Wireless Mouse",
                "Ergonomic bluetooth mouse with 3-year battery life",
                new BigDecimal("1299.00"), 100);

        Product p3 = new Product("Mechanical Keyboard",
                "RGB backlit mechanical keyboard with Cherry MX switches",
                new BigDecimal("4599.00"), 50);

        Product p4 = new Product("USB-C Hub",
                "7-in-1 USB-C hub with HDMI, SD card, and USB 3.0 ports",
                new BigDecimal("2199.00"), 75);

        Product p5 = new Product("Monitor 27-inch",
                "4K IPS display monitor with 144Hz refresh rate",
                new BigDecimal("32500.00"), 15);

        Product p6 = new Product("Webcam HD",
                "1080p HD webcam with built-in microphone - DISCONTINUED",
                new BigDecimal("2899.00"), 0);

        productRepository.save(p1);
        productRepository.save(p2);
        productRepository.save(p3);
        productRepository.save(p4);
        productRepository.save(p5);
        productRepository.save(p6);

        System.out.println(" ✅ Inserted 6 products into H2 database.");
        System.out.println("\n ACCESS THE APP:");
        System.out.println("   🌐 Web UI  → http://localhost:8080/inventory");
        System.out.println("   🔗 REST API → http://localhost:8080/api/products");
        System.out.println("   🗄️  H2 DB   → http://localhost:8080/h2-console");
        System.out.println("       JDBC URL: jdbc:h2:mem:retaildb");
        System.out.println("       Username: sa  |  Password: (leave blank)");
        System.out.println("========================================\n");
    }
}

# FSAD SKILL-2 – Retail Inventory System
## Hibernate CRUD Operations | Spring Boot + H2 In-Memory DB

> **No MySQL required!** Uses H2 embedded database — runs entirely inside the Java app.

---

## 🚀 How to Run in STS (Spring Tool Suite)

1. **Import the project:**
   - File → Import → Maven → Existing Maven Projects
   - Browse to extracted folder → Finish

2. **Run the app:**
   - Right-click `RetailInventoryApplication.java` → Run As → **Spring Boot App**

3. **Access the app:**
   | URL | What it is |
   |-----|-----------|
   | http://localhost:8080/ | Redirects to inventory UI |
   | http://localhost:8080/inventory | **Web UI (CRUD)** |
   | http://localhost:8080/api/products | REST API JSON |
   | http://localhost:8080/h2-console | H2 DB Console |

4. **H2 Console Login:**
   - JDBC URL: `jdbc:h2:mem:retaildb`
   - Username: `sa`
   - Password: *(leave blank)*

---

## 📋 CRUD Operations Covered

| # | Operation | Layer | Details |
|---|-----------|-------|---------|
| 1 | **CREATE** | Service + Controller | Add single/multiple products |
| 2 | **READ ALL** | GET /api/products | Fetch all products |
| 3 | **READ BY ID** | GET /api/products/{id} | Fetch specific product |
| 4 | **UPDATE PRICE** | PATCH /api/products/{id}/price | Update only price |
| 5 | **UPDATE QTY** | PATCH /api/products/{id}/quantity | Update only quantity |
| 6 | **UPDATE FULL** | PUT /api/products/{id} | Update all fields |
| 7 | **DELETE** | DELETE /api/products/{id} | Delete discontinued product |

---

## 🗂️ Project Structure

```
RetailInventory/
├── src/main/java/com/fsad/inventory/
│   ├── RetailInventoryApplication.java   ← Main class
│   ├── DataInitializer.java              ← Seeds 6 sample products on startup
│   ├── entity/
│   │   └── Product.java                  ← @Entity with JPA annotations
│   ├── repository/
│   │   └── ProductRepository.java        ← JpaRepository (Hibernate)
│   ├── service/
│   │   └── ProductService.java           ← CRUD business logic
│   └── controller/
│       ├── ProductController.java        ← REST API (@RestController)
│       ├── InventoryController.java      ← Web UI (@Controller)
│       └── HomeController.java           ← Root redirect
├── src/main/resources/
│   ├── application.properties            ← H2 + JPA config
│   └── templates/
│       └── inventory.html                ← Thymeleaf UI
└── pom.xml                               ← Spring Boot + H2 + JPA deps
```

---

## 🔑 Hibernate ID Generation Strategies

In `Product.java`, change `@GeneratedValue` to observe different PK values:

```java
// Strategy 1: AUTO (Hibernate decides)
@GeneratedValue(strategy = GenerationType.AUTO)

// Strategy 2: IDENTITY (DB auto-increment) ← currently active
@GeneratedValue(strategy = GenerationType.IDENTITY)

// Strategy 3: SEQUENCE (DB sequence object)
@GeneratedValue(strategy = GenerationType.SEQUENCE)
```

---

## 🔗 REST API Examples (use Postman or browser)

```
GET    http://localhost:8080/api/products
GET    http://localhost:8080/api/products/1
POST   http://localhost:8080/api/products
       Body: {"name":"Monitor","description":"4K","price":25000,"quantity":10}
PUT    http://localhost:8080/api/products/1
       Body: {"name":"Updated","description":"...","price":20000,"quantity":5}
PATCH  http://localhost:8080/api/products/1/price
       Body: {"price": 19999.00}
PATCH  http://localhost:8080/api/products/1/quantity
       Body: {"quantity": 0}
DELETE http://localhost:8080/api/products/6
```

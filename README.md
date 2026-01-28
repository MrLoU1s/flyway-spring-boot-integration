# 🚀 Spring Boot Flyway Migration Demo

This project serves as a practical demonstration of **Database Version Control** and **Schema Evolution** using **Spring Boot** and **Flyway**. It showcases how to manage complex database changes, handle dependencies between migrations, and resolve schema validation conflicts in a production-grade environment.

> **Why this project?**  
> In modern software development, database schemas are never static. This project illustrates the "Code-First" approach to database management, ensuring that schema changes are versioned, reproducible, and consistent across all environments.

---

## 🛠️ Tech Stack

*   **Framework:** Spring Boot 3.x
*   **Language:** Java 21
*   **Database Migration:** Flyway
*   **Database:** PostgreSQL
*   **ORM:** Spring Data JPA / Hibernate
*   **Utilities:** Lombok, ModelMapper
*   **Build Tool:** Maven

---

## 💡 Key Concepts Demonstrated

### 1. Database Version Control
Just as Git manages source code, Flyway is used here to manage the database lifecycle. The project demonstrates a linear migration history:
*   **V1:** Initializing the `employee` table.
*   **V2:** Introducing the `department` table and establishing Foreign Key relationships.
*   **V3:** Refactoring schema (renaming columns) to demonstrate how to handle legacy data structures.

### 2. Handling Circular Dependencies
A common challenge in database design is circular dependencies (e.g., Table A needs Table B, but Table B isn't created yet).
*   **Problem:** Attempting to create a Foreign Key in `V1` for a table created in `V2`.
*   **Solution:** Decoupled the migration logic. `V1` creates the base table, while `V2` handles the creation of the dependent table and *then* alters the first table to add the relationship.

### 3. Schema Validation & Checksums
Flyway ensures integrity by calculating checksums for migration scripts.
*   **Scenario:** Modifying an already applied migration script causes a checksum mismatch.
*   **Resolution:** Configured Flyway to handle validation errors gracefully during development (`spring.flyway.clean-on-validation-error=true`), demonstrating an understanding of dev-vs-prod configurations.

### 4. JPA & Hibernate Integration
*   **Entity Mapping:** precise mapping of Java Entities to Database Tables using JPA annotations.
*   **Naming Strategies:** Resolving conflicts between Java naming conventions (camelCase) and Database conventions (snake_case), specifically handling edge cases like `dpt_Title` vs `dpt_title`.

---

## 📂 Migration History

The `src/main/resources/db/migration` folder contains the evolutionary history of the database:

| Version | Description | Technical Highlight |
| :--- | :--- | :--- |
| **V1** | `initialise_db.sql` | Creates `employee` table with constraints. |
| **V2** | `adding_department.sql` | Creates `department` table & adds FK to `employee`. |
| **V3** | `update_department_title.sql` | Renames `dpt_title` column to `department_title`. |

---

## ⚙️ Configuration Highlights

The `application.properties` file is tuned for strict validation to catch errors early:

```properties
# Hibernate validates the schema against Entities at startup
spring.jpa.hibernate.ddl-auto=validate

# Flyway Configuration
spring.flyway.enabled=true
spring.flyway.baseline-on-migrate=true

# Development Mode: Auto-clean on checksum mismatch (Use with caution!)
spring.flyway.clean-on-validation-error=true
spring.flyway.clean-disabled=false
```

---

## 🚀 How to Run

1.  **Prerequisites:**
    *   Java 21 SDK
    *   PostgreSQL running on port `5432`
    *   Maven

2.  **Database Setup:**
    Create a database named `postgres` (or update `application.properties`).

3.  **Build & Run:**
    ```bash
    mvn spring-boot:run
    ```

4.  **Verify:**
    Check your database tool (e.g., DBeaver). You will see the `flyway_schema_history` table tracking the migrations, along with the `employee` and `department` tables.

---

## 👨‍💻 Author

**Muiyuro Codes**  
*Demonstrating proficiency in Backend Development and Database Architecture.*

# 📚 Book Management System (Spring Boot CRUD Practical)

A lightweight, production-ready Spring Boot web application for managing a collection of books. This project implements a clean full-stack architecture using **Spring MVC**, **Spring Data JPA**, and **Thymeleaf**, following standard data-separation guidelines via **DTOs**.

---

## 🛠️ Tech Stack & Architecture

- **Backend:** Java 17+, Spring Boot, Spring Data JPA
- **Frontend:** Thymeleaf, Semantic HTML5, External CSS3
- **Database:** H2 Database / MySQL (Configurable via profiles)
- **Architecture Pattern:** Controller ➡️ Service ➡️ Repository ➡️ DB (Decoupled using Entities & DTOs)

---

## 📂 Project Structure

```text
src/main/java/com/miller/exam_practical/
│
├── controller/
│   └── BookController.java      # Handles HTTP GET/POST and view routing
├── dto/
│   └── BookDTO.java             # Plain Java object used for UI layer mapping
├── model/
│   └── Book.java                # Core Database Entity (JPA mapping)
├── repo/
│   └── BookRepo.java            # Spring Data JPA Data Access Interface
└── service/
    └── BookService.java         # Encapsulates business logic & manual object mapping
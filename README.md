# ⚔️ RPG-CRM — Backend Service

> **Part of the RPG-CRM Full-Stack Ecosystem**  
> 🔗 [**Frontend Repository**]([url](https://github.com/TailovRabadan/rpgcrm-frontend/blob/master/README.md)https://github.com/TailovRabadan/rpgcrm-frontend/blob/master/README.md)

Gamified task & sprint management platform built with **Java** and **Spring Boot 4**. Completing sprint tasks deals real damage to Raid Bosses, awards XP to heroes, and fills the Guild Treasury for team rewards.

---

## 🏗️ System Architecture

```text
[ React + TypeScript + Vite ]  ──( REST API + JWT )──>  [ Spring Boot 4 Backend ]  ──>  [ PostgreSQL + Flyway ]
    (rpgcrm-frontend)                                         (rpgcrm-backend)
```

---

## 🛠️ Tech Stack

* **Core:** Java 21+, Spring Boot 4, Spring Web, Spring Data JPA
* **Database & Migrations:** PostgreSQL, Flyway (`V1__init_schema.sql`), Docker Compose
* **Security:** Spring Security, BCrypt Password Hashing, Thin JWT (`HMAC-SHA256`), DB-backed RBAC
* **API Documentation:** Springdoc OpenAPI / Swagger UI

---

## 🚀 Quick Start

### 1. Configure Environment Variables
Copy `.env.example` to `.env` in the project root and set a 256-bit secret key (`openssl rand -hex 32`):
```bash
cp .env.example .env
```

### 2. Run the Application
Start PostgreSQL via Docker Compose and launch the Spring Boot server:
```bash
./gradlew bootRun
```

* **API Base URL:** `http://localhost:8080/api/v1`
* **Swagger UI:** `http://localhost:8080/swagger-ui.html`

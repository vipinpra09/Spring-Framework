# Spring Framework

A learning repository for practicing **Spring Framework** and **Spring Boot** concepts with Java. It contains hands-on examples and a CRUD application covering the core backend concepts used in modern Java development.

## Overview

This repository is focused on learning Spring through practical implementation rather than only theory. The current project setup uses Spring Boot with Spring Data JPA, Web MVC, PostgreSQL, and Bean Validation. fileciteturn15file0L2-L2

## Topics Covered

- Spring Framework fundamentals
- Spring Boot
- Dependency Injection
- Inversion of Control (IoC)
- REST API development
- Controller and Service layers
- Spring MVC
- Spring Data JPA
- Hibernate / ORM
- CRUD operations
- PostgreSQL database integration
- DTOs
- Request validation
- Exception handling
- Maven project management

## Projects

### `SpringCrudDemo`

A Spring Boot CRUD application for practicing database-backed REST APIs.

**Main technologies:**

- Java
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- PostgreSQL
- Spring Validation
- Maven

The root Maven project currently uses Spring Boot `4.1.0` and Java `26`. fileciteturn15file0L2-L2

### `demo`

A separate Spring practice module containing examples created while learning Spring concepts.

## Project Structure

```text
Spring-Framework/
├── .mvn/
├── SpringCrudDemo/
├── demo/
├── src/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Prerequisites

Install the following before running the project:

- **JDK 26**
- **Maven** (or use the included Maven Wrapper)
- **PostgreSQL**
- IntelliJ IDEA / VS Code / another Java IDE

## Running the Project

Clone the repository:

```bash
git clone https://github.com/vipinpra09/Spring-Framework.git
cd Spring-Framework
```

Build the application:

```bash
./mvnw clean install
```

On Windows:

```powershell
mvnw.cmd clean install
```

Run the Spring Boot application:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
mvnw.cmd spring-boot:run
```

You can also run the main Spring Boot application class directly from your IDE.

## PostgreSQL Configuration

Configure your PostgreSQL connection in the application's `application.properties` or `application.yml` file.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the database name, username, and password with your local PostgreSQL configuration.

**Never commit real passwords, API keys, or other secrets to GitHub.**

## Typical REST API Flow

```text
Client
  ↓
Controller
  ↓
Service
  ↓
Repository
  ↓
JPA / Hibernate
  ↓
PostgreSQL
```

This layered architecture keeps HTTP handling, business logic, persistence, and database operations separated.

## Learning Roadmap

The repository can be used as a progression through Java backend development:

1. Spring Core
2. IoC and Dependency Injection
3. Spring Boot
4. Spring MVC
5. REST APIs
6. Controller and Service layers
7. DTOs and Validation
8. Spring Data JPA
9. Hibernate
10. PostgreSQL integration
11. Exception Handling
12. Spring Security
13. Production-ready backend development

## Purpose

This repository is primarily a **learning and practice project**. New examples and Spring concepts can be added as the learning journey progresses.

## Author

**Vipin Prajapati**

GitHub: [@vipinpra09](https://github.com/vipinpra09)

---

Built while learning Java backend development with Spring and Spring Boot.
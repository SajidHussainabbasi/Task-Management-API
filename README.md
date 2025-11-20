# Task Management API

## 🧩 Description
A simple **Spring Boot REST API** for managing tasks.  
Each task includes: `id`, `title`, `description`, `dueDate`, and `assignedUser`.  
The API ensures that **titles are at least 3 characters**, **due dates are in the future**, and throws **TaskNotFoundException** when appropriate.

---

## ⚙️ Features
- **GET api/tasks** → Retrieve all tasks
- **POST api/tasks** → Add a new task (returns 201 CREATED)
- **GET api/tasks/{id}** → Retrieve a task by ID
- **PUT api/tasks/{id}** → Update an existing task
- **DELETE api/tasks/{id}** → Delete a task

---

## 💡 Concepts Used
- **Spring Boot** for building RESTful APIs
- **Spring Data JPA** for ORM and database operations
- **PostgreSQL** database support
- **Validation** using annotations like `@NotBlank`, `@Size`, `@Future`
- **Service-layer Business Logic** (no logic in Controller)
- **DTO (Data Transfer Object)** pattern for request/response separation (`TaskCreateRequest`, `TaskResponse`)
- **Mapper Layer** using **MapStruct** for entity ↔ DTO mapping
- **Exception Handling** with `TaskNotFoundException` and `IllegalArgumentException`
- **Layered Architecture** → `Controller → Service → Repository → Mapper → Model → DTO → Exception`
- **POST/PUT Operation Flow** → `DTO → Validation → Mapper → Entity → Repository → Database`

---

## 🧠 Learning Focus
- Writing **custom validation** and exception handling in Spring Boot
- Structuring backend services with **DTOs**
- Handling proper HTTP response codes (201 CREATED, 404 NOT FOUND)
- Maintaining **clean, maintainable, and testable code**

---

## 🧑‍💻 Developed By
**Name:** Sajid Hussain  
**Project:** Task Management API  
**Language:** ☕ Java  
**Date:** 20 November 2025

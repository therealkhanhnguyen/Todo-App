# Todo Fullstack App

A beginner-friendly **fullstack Todo application** built with:

- **Backend**: Spring Boot (Java 17, Maven, H2 in-memory database)
- **Frontend**: Angular 17 (standalone APIs, HttpClient, new `@if` / `@for` syntax)

This project demonstrates how to connect a RESTful backend with a modern Angular frontend.

---

## 📂 Project Structure

Todo-App/
  backend/ # Spring Boot REST API
  frontend/ # Angular UI

---

## ⚙️ Backend (Spring Boot)

- **Stack**: Java 17, Spring Boot 3, Spring Web, Spring Data JPA, H2 Database
- **Endpoints** (all prefixed with `/api/todos`):
  - `GET /api/todos` → list all todos
  - `POST /api/todos` → create a new todo
  - `PUT /api/todos/{id}` → update todo
  - `PATCH /api/todos/{id}/done?done={true|false}` → toggle done state
  - `DELETE /api/todos/{id}` → delete todo

### Run the backend
```bash
cd backend
./mvnw spring-boot:run
Runs on http://localhost:8080

Frontend (Angular)

Stack: Angular 17, HttpClient, standalone components, modern control flow

Features:

Add a todo

List all todos

Toggle completed state

Delete todo

Simple error/loading states
cd frontend
npm install
npm start
Runs on http://localhost:4200

Connecting Frontend & Backend

The Angular app uses HttpClient to call the Spring Boot REST API.

By default, the backend allows CORS for http://localhost:4200.

Alternatively, configure an Angular proxy (proxy.conf.json) to route /api calls to the backend.

# Spring Boot Task API

A simple REST API to manage task, built with Spring Boot

---

## 🚀 Features

- Create task
- Get all tasks
- Get task by ID
- Update tasks
- Delete tasks
- Input validation
- Global exception handling

## 🛠️ Tech Stack

- Java 17
- Spring boot
- Spring Data JPA
- H2 Database
- Maven
- Docker 

---

## 📦 Run locally

```bash
./mvn spring-boot:run
```

## 🐳 Run with Docker

docker build -t taskapi .

- Run the container

docker run -p 8080:8080 taskapi

## API Endpoints

- Get all task
  GET /tasks

- Get task by id
  GET /tasks/{id}

- Create task
  POST /tasks

- Update task
  PUT /tasks/{id}

- Delete task
  DELETE /tasks/{id}

## ‼️ Validation

 - tittle must not be black

## ⚠️ Error Handling

- 400 -> Validation error
- 404 -> Task not found

## 😎 @Author 

Daniel Claros

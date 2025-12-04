# Employee Management System (Spring Boot + MySQL)

## Overview
RESTful API for employee CRUD built with Spring Boot, Spring Data JPA and MySQL.

## Tech
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MySQL
- Maven

## Run
1. Install MySQL and create database `ems_db`:
   ```sql
   CREATE DATABASE ems_db;
   ```
2. Update `src/main/resources/application.properties` with your DB credentials.
3. Build and run:
   ```bash
   mvn clean package
   mvn spring-boot:run
   ```

## Endpoints
- POST /api/employees
- GET /api/employees
- GET /api/employees/{id}
- PUT /api/employees/{id}
- DELETE /api/employees/{id}

## Notes
- This project uses simple DTOs and a Mapper util.
- For production, consider adding security, tests, and Dockerfile.

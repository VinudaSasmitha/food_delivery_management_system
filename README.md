# Food Delivery Management System

A Spring Boot REST API for managing restaurant menus, customers, food orders, courier assignments, delivery services, and payments. Developed using Java and Object-Oriented Programming principles.

Spring Boot REST API starter project for a single-restaurant food delivery coursework project.

## Technology
- Java 21
- Spring Boot 3.5.7
- Maven
- Spring Web
- Jakarta Validation
- Lombok (available if needed)
- Spring Boot Starter Test

## Important design note
This starter uses no database dependency. The planned repository layer will use in-memory Java `Map` collections, in line with the coursework approach discussed.

## Package structure
- `entity` - domain classes
- `enums` - fixed statuses and payment methods
- `repository` - in-memory repositories (to be implemented)
- `service` - business logic (to be implemented)
- `controller` - REST endpoints (to be implemented)
- `dto` - API request/response objects
- `exception` - exception handling
- `config` - application configuration
- `validation` - custom validation

## Run
Open this folder in IntelliJ IDEA as a Maven project, wait for Maven dependencies to download, then run `FoodDeliverySystemApplication`.

Alternatively, if Maven is installed:
```bash
mvn spring-boot:run
```

## Current status
This is a starter scaffold. The 11 domain class files are created, but their attributes, constructors, relationships, business logic, repositories and controllers are intentionally left for implementation step by step.

The delivery fee methods deliberately throw `UnsupportedOperationException` until the exact Variant A fee rules are implemented.

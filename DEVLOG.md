# Development Log (DEVLOG)

**Project:** Food Delivery Management System  
**Student:** Vinuda Edirisooriya  
**Student ID:** w2181906  
**Technology:** Java, Spring Boot, Maven

---

## Development Activities

### 2026-12-09 – Coursework Analysis and Planning
- Reviewed the coursework specification and identified the main functional and technical requirements.
- Planned the main entities and overall structure of the Food Delivery Management System.
- Identified the required relationships between restaurants, menu items, customers, orders, couriers, payments, and deliveries.

### 2026-12-12 – Initial Project Setup
- Created the Spring Boot project structure.
- Configured the Maven project and Java version.
- Organised the application into packages for entities, repositories, services, controllers, DTOs, enums, exceptions, and configuration.

### 2026-12-22 – Entity Development
- Started implementing the main domain entities.
- Developed the Restaurant and MenuItem classes.
- Worked on the menu item inheritance structure using FoodItem, DrinkItem, and DessertItem.
- Reviewed entity attributes, constructors, encapsulation, and validation requirements.

### 2026-12-23 – Repository and Service Development
- Worked on repository interfaces and in-memory repository implementations.
- Used Java Map collections to store and retrieve application data.
- Started implementing service-layer operations to manage business logic separately from controllers and repositories.

### 2026-12-27 – Core Domain Implementation
- Continued implementing the remaining domain classes, including Customer, Courier, Order, OrderItem, Payment, and Delivery-related classes.
- Worked on the abstract Delivery class and its specialised delivery types.
- Reviewed relationships between the main entities.

### 2026-12-28 – Delivery Logic and Debugging
- Worked on delivery-related business logic.
- Investigated compilation errors and issues related to courier assignment.
- Corrected implementation issues and reviewed how delivery subclasses work with the common Delivery parent class.

### 2026-12-29 – REST API Development
- Worked on REST controller endpoints for the main application features.
- Added request and response DTOs where required.
- Improved exception handling for API requests.
- Reviewed endpoint behaviour and HTTP response handling.

### 2026-12-30 – Validation and Business Rules
- Worked on input validation and business rule enforcement.
- Reviewed validation for entity and request data.
- Worked on delivery fee calculation using the Strategy pattern.
- Reviewed configuration for selecting the delivery fee strategy.
- Investigated and corrected application errors.

### 2026-12-31 – API Improvements and Final Review
- Reviewed the application structure and existing API endpoints.
- Worked on improving API documentation and Swagger/OpenAPI descriptions.
- Reviewed startup sample data and in-memory repository behaviour.
- Worked on improving unit test coverage for important service operations.
- Updated project documentation and reviewed the remaining verification requirements.

---

## Final Verification Record

Complete this section after running the commands on your own machine.

## Final Verification Record

| Item | Verification |
|---|---|
| Verification date | 2026-12-31 |
| Java version | OpenJDK 27.0.1.1 |
| Build command | `.\mvnw.cmd clean package` |
| Test command | `.\mvnw.cmd test` |
| Build result | PASS |
| Test result | PASS |
| Number of tests | 30 |
| Additional notes | All 30 tests passed successfully. No test failures were reported. |

---

## Final Notes

The project was developed incrementally, starting with requirement analysis and domain modelling, followed by entity implementation, repositories, services, REST APIs, validation, business rules, and testing.

The final application should be verified by running the Maven build and test commands in a network-enabled environment. Only actual verification results should be recorded here.

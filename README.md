# Food Delivery Management System

A Spring Boot REST API for managing a restaurant food delivery system. The application follows object-oriented programming principles and a layered architecture consisting of Controller, Service, and Repository layers. It uses in-memory `Map`-based repositories to manage application data.

## Coursework Allocation

- **Domain:** Food Delivery Management System
- **Variant Rule:** Variant A – Distance-based delivery fee
- **Personal Extension:** Popular Menu Items (`GET /api/popular-items`)

## Technology Stack

- Java 21
- Spring Boot 4.2.1
- Apache Maven
- Spring Web MVC
- Jakarta Bean Validation
- JUnit 5
- Mockito
- Springdoc OpenAPI / Swagger UI

## Project Structure

The application is organised into the following packages:

```text
src/main/java/com/fooddelivery/
├── config/       Spring configuration
├── controller/  REST API endpoints
├── dto/         Request DTOs and validation rules
├── enums/       Order, payment, delivery and item categories
├── exception/   Custom exceptions and global error handling
├── model/       Domain entities and subclasses
├── repository/  Repository interfaces and in-memory implementations
├── service/     Business logic
└── strategy/    Delivery fee calculation strategies
```

## Running the Application

### Prerequisites

- Java Development Kit (JDK) 21 or compatible version
- Internet connection for downloading Maven dependencies
- IntelliJ IDEA or another Java IDE (optional)

### Start the Application

1. Clone or download the project.
2. Open the project folder in IntelliJ IDEA as a Maven project.
3. Open Windows PowerShell in the project root directory.
4. Run the following command:

```powershell
.\mvnw.cmd spring-boot:run
```

The application will start on the configured server port.

**Default application URL:** `http://localhost:8080`

### Swagger UI

Swagger UI provides an interactive interface for exploring and testing the REST API endpoints.

`http://localhost:8080/swagger-ui/index.html`

Alternative URL:

`http://localhost:8080/swagger-ui.html`

### OpenAPI Documentation

The generated OpenAPI JSON documentation is available at:

`http://localhost:8080/v3/api-docs`

> Note: If the server port is changed in `application.properties`, update the URLs above accordingly.

## Sample Data

On application startup, the in-memory repositories are populated with demonstration data.

The sample data includes five records for each of the following core resources:

- Restaurants
- Menu Items
- Customers
- Couriers
- Orders

The application uses in-memory storage rather than a persistent database. Therefore, the sample data and any changes made through the API are reset when the application restarts.

## Main API Endpoints

| Resource | Base Path | Main Operations |
|---|---|---|
| Restaurants | `/api/restaurants` | Create, list, get by ID, update and delete |
| Menu Items | `/api/menu-items` | Create, list, get by ID, update, delete, list available and search |
| Customers | `/api/customers` | Create, list, get by ID, update, delete and list active |
| Couriers | `/api/couriers` | Create, list, get by ID, update, delete and list available |
| Orders | `/api/orders` | Create, list, get by ID, update status and manage order items |
| Payments | `/api/payments` | Create, list and get payment records |
| Deliveries | `/api/deliveries` | Create, list, get by ID, filter by courier, update status and calculate fee |
| Popular Items | `/api/popular-items` | Retrieve popular menu items |

## Layered Architecture

The application follows a layered architecture to separate API handling, business logic, and data access.

```mermaid
flowchart TD
    Client[Swagger UI / REST Client] --> Controller[Controller Layer]
    Controller --> Service[Service Layer]
    Service --> Repository[Repository Interfaces]
    Repository --> Memory[In-Memory Map Implementations]
    Service --> Domain[Domain Model and Business Rules]
    Service --> Strategy[Delivery Fee Strategy]
    Config[Spring Configuration] --> Strategy
```

### Controller Layer

- Handles incoming HTTP requests.
- Accepts request data through DTOs.
- Calls the appropriate service methods.
- Returns HTTP responses to clients.

### Service Layer

- Contains application business logic.
- Coordinates operations between repositories and domain objects.
- Enforces business rules and validation requirements.
- Uses the delivery fee strategy when calculating delivery charges.

### Repository Layer

- Defines repository interfaces for data access.
- Provides in-memory implementations using Java `Map` collections.
- Supports operations such as saving, finding, updating, and deleting records.

## Domain Model and Inheritance

The application uses object-oriented inheritance to represent different menu item and delivery types.

### Menu Item Inheritance

`MenuItem` is an abstract parent class with the following specialised subclasses:

- `FoodItem`
- `DrinkItem`
- `DessertItem`

### Delivery Inheritance

`Delivery` is an abstract parent class with the following specialised subclasses:

- `StandardDelivery`
- `ExpressDelivery`
- `ScheduledDelivery`

```mermaid
classDiagram
    class MenuItem {
        <<abstract>>
    }
    class FoodItem
    class DrinkItem
    class DessertItem

    MenuItem <|-- FoodItem
    MenuItem <|-- DrinkItem
    MenuItem <|-- DessertItem

    class Delivery {
        <<abstract>>
    }
    class StandardDelivery
    class ExpressDelivery
    class ScheduledDelivery

    Delivery <|-- StandardDelivery
    Delivery <|-- ExpressDelivery
    Delivery <|-- ScheduledDelivery

    Restaurant "1" --> "0..*" MenuItem
    Customer "1" --> "0..*" Order
    Restaurant "1" --> "0..*" Order
    Order "1" --> "1..*" OrderItem
    MenuItem "1" --> "0..*" OrderItem
    Order "1" --> "0..1" Payment
    Order "1" --> "0..1" Delivery
    Courier "1" --> "0..*" Delivery
```

## Class Relationships Across Layers

The following diagram illustrates the main dependencies between controllers, services, repositories, and delivery fee strategies.

```mermaid
classDiagram
    RestaurantController --> RestaurantService
    MenuItemController --> MenuItemService
    CustomerController --> CustomerService
    CourierController --> CourierService
    OrderController --> OrderService
    PaymentController --> PaymentService
    DeliveryController --> DeliveryService
    PopularItemController --> PopularItemService

    RestaurantService --> RestaurantRepository
    RestaurantService --> OrderRepository
    MenuItemService --> MenuItemRepository
    CustomerService --> CustomerRepository
    CustomerService --> OrderRepository
    CourierService --> CourierRepository
    OrderService --> OrderRepository
    OrderService --> CustomerRepository
    OrderService --> RestaurantRepository
    OrderService --> PaymentRepository
    OrderService --> DeliveryRepository
    PaymentService --> PaymentRepository
    DeliveryService --> DeliveryRepository
    DeliveryService --> OrderRepository
    DeliveryService --> CourierRepository
    DeliveryService --> DeliveryFeeStrategy
    PopularItemService --> OrderRepository

    RestaurantRepository <|.. InMemoryRestaurantRepository
    MenuItemRepository <|.. InMemoryMenuItemRepository
    CustomerRepository <|.. InMemoryCustomerRepository
    CourierRepository <|.. InMemoryCourierRepository
    OrderRepository <|.. InMemoryOrderRepository
    PaymentRepository <|.. InMemoryPaymentRepository
    DeliveryRepository <|.. InMemoryDeliveryRepository

    DeliveryFeeStrategy <|.. DistanceBasedFeeStrategy
    DeliveryFeeStrategy <|.. FlatFeeStrategy
```

## Order Summary API (F8)

The application provides an order summary endpoint:

`GET /api/orders/summary`

This endpoint returns:

- Total number of orders.
- Revenue generated from payments with `PAID` status.
- Number of orders grouped by order status.

This provides a summary of important order information for monitoring the restaurant's operations.

## Personal Extension – Popular Menu Items (F9)

The application includes a popular menu items feature.

**Endpoint:**

`GET /api/popular-items?limit=3`

This endpoint retrieves the best-selling menu items based on the quantity ordered.

- The `limit` parameter controls the maximum number of items returned.
- Popularity is calculated using ordered item quantities.
- Cancelled orders are excluded from the calculation.

## Menu Item Search API

The application supports searching menu items using optional query parameters.

**Endpoint:**

`GET /api/menu-items/search`

The following filters are supported:

| Parameter | Description | Example |
|---|---|---|
| `name` | Case-insensitive partial name match | `name=chicken` |
| `category` | Item category: `FOOD`, `DRINK` or `DESSERT` | `category=FOOD` |
| `restaurantId` | Filter by restaurant ID | `restaurantId=1` |
| `minPrice` | Inclusive minimum price | `minPrice=500` |
| `maxPrice` | Inclusive maximum price | `maxPrice=1500` |
| `availableOnly` | Return available items only when true | `availableOnly=true` |

**Example request:**

```text
GET /api/menu-items/search?name=chicken&category=FOOD&minPrice=500&maxPrice=1500&availableOnly=true
```

### Search Behaviour

- Name matching is case-insensitive.
- Partial name matching is supported.
- Price boundaries are inclusive.
- Multiple filters can be combined.
- Negative prices are rejected.
- A minimum price greater than the maximum price is rejected with `400 Bad Request`.

## Request Validation and Error Handling

The application uses Jakarta Bean Validation to validate incoming request data through DTOs.

Current validation rules include:

- IDs must be positive.
- Required text fields cannot be blank.
- Text fields have maximum length restrictions.
- Email addresses must follow a valid email format.
- Phone numbers must contain 10–15 digits, with an optional leading `+`.
- Prices, amounts, distances, and quantities must be positive where required.
- Delivery types must be `STANDARD`, `EXPRESS`, or `SCHEDULED`.
- Express deliveries require an express surcharge.
- Scheduled deliveries require a future scheduled time.
- Order items are validated as nested request objects.

Invalid request data is handled through `GlobalExceptionHandler` and returned with an appropriate HTTP error response, such as `400 Bad Request`.

Custom exceptions are also used to handle application-level errors, including requests for resources that do not exist and business rule violations.

## Delivery Fee Configuration

The application uses the Strategy design pattern to support different delivery fee calculation rules.

The active strategy is selected through `application.properties`.

**Configuration file:**

`src/main/resources/application.properties`

### Available Strategies

**1. Distance-Based Delivery Fee – Variant A**

```properties
delivery.fee.rule=distance
delivery.fee.rate-per-km=50
```

The delivery fee is calculated using the delivery distance and configured rate:

`Delivery Fee = Distance (km) × Rate per km`

**2. Flat Fee Strategy**

```properties
delivery.fee.rule=flat
delivery.fee.flat-amount=300
```

This strategy applies a fixed delivery fee.

Express deliveries also include the configured express surcharge.

The strategy configuration allows the delivery fee calculation method to be changed without modifying the main delivery service logic.

## Testing

The project uses JUnit 5 and Mockito for automated testing.

Run the tests using Windows PowerShell:

```powershell
.\mvnw.cmd test
```

The test suite covers:

- Application context loading.
- Order business rules.
- Delivery fee strategy calculations.
- Delivery service operations using Mockito.
- Restaurant service operations.
- Menu item search functionality.
- Order summary functionality.
- Popular items functionality.
- Restaurant controller testing using `@WebMvcTest`.

**Final verification:** 30 tests passed successfully during the recorded verification.

## Build the Project

To clean and build the project, run:

```powershell
.\mvnw.cmd clean package
```

Maven may need an internet connection to download project dependencies, particularly during the first build.

## Limitations

- The application currently uses in-memory `Map`-based repositories.
- No persistent database is configured.
- All application data is reset when the application restarts.
- The sample data is intended for demonstration and testing purposes.

## AI Usage Declaration

AI tools were used as supporting tools during development for requirement clarification, code review, debugging, selected implementation assistance, and documentation improvements.

The AI usage declaration is documented separately in:

`AI_USAGE_DECLARATION.md`

## Author

**Vinuda Edirisooriya**  
Student ID: `w2181906`


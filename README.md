# 🌍 Travel Expense Tracker

A full-stack web application built with **Spring Boot 4** and **Thymeleaf** to track and manage travel expenses across multiple trips. Monitor budgets, categorize spending, and view detailed dashboards — all in one place.

---

## ✨ Features

- **Trip Management** — Create, update, and delete trips with budget tracking
- **Expense Tracking** — Log expenses with categories (Food, Hotel, Travel, Shopping, Entertainment)
- **Budget Monitoring** — Real-time budget status showing spent, remaining, and over-budget alerts
- **Category Summary** — Breakdown of expenses by category for each trip
- **Trip Dashboard** — At-a-glance view of trip stats including top spending category and total expenses
- **REST API** — Full CRUD REST endpoints with Swagger/OpenAPI documentation
- **Thymeleaf UI** — Server-rendered HTML pages for managing trips and expenses

---

## 🛠️ Tech Stack

| Layer        | Technology                          |
|-------------|-------------------------------------|
| **Backend**  | Java 17, Spring Boot 4.1            |
| **Frontend** | Thymeleaf, HTML5, CSS3              |
| **Database** | MySQL                               |
| **ORM**      | Spring Data JPA / Hibernate         |
| **API Docs** | SpringDoc OpenAPI (Swagger UI)      |
| **Build**    | Maven                               |
| **Other**    | Lombok, Bean Validation             |

---

## 📁 Project Structure

```
src/main/java/com/prakash/travel_expense_tracker/
├── TravelExpenseTrackerApplication.java   # Main entry point
├── category/
│   └── ExpenseCategory.java               # Enum: FOOD, HOTEL, TRAVEL, SHOPPING, ENTERTAINMENT
├── expense/
│   ├── Expense.java                       # Entity
│   ├── ExpenseController.java             # REST API endpoints
│   ├── ExpenseRepo.java                   # JPA Repository
│   ├── ExpenseRequestDTO.java             # Request DTO
│   ├── ExpenseResponseDTO.java            # Response DTO
│   └── ExpenseService.java                # Business logic
├── trip/
│   ├── Trip.java                          # Entity
│   ├── TripController.java                # REST API endpoints
│   ├── TripRepo.java                      # JPA Repository
│   ├── TripRequestDTO.java                # Request DTO
│   ├── TripResponseDTO.java               # Response DTO
│   ├── TripService.java                   # Business logic
│   ├── TripSummaryDTO.java                # Summary DTO
│   ├── TripDashboardDTO.java              # Dashboard DTO
│   ├── BudgetStatusDTO.java               # Budget status DTO
│   └── TopCategoryDTO.java                # Top category DTO
├── view/
│   ├── HomeController.java                # Home page controller
│   └── DashboardViewController.java       # Thymeleaf view controller
└── exception/
    ├── ExpenseNotFoundException.java       # Custom exception
    ├── TripNotFoundException.java          # Custom exception
    └── GlobalExceptionHandler.java         # Global error handler
```

---

## 🔗 API Endpoints

### Trips

| Method   | Endpoint                        | Description                  |
|----------|---------------------------------|------------------------------|
| `GET`    | `/trips`                        | Get all trips                |
| `POST`   | `/trips`                        | Create a new trip            |
| `GET`    | `/trips/{id}`                   | Get trip by ID               |
| `PUT`    | `/trips/{id}`                   | Update a trip                |
| `DELETE` | `/trips/{id}`                   | Delete a trip                |
| `GET`    | `/trips/{id}/summary`           | Get trip summary             |
| `GET`    | `/trips/{id}/expenses`          | Get all expenses for a trip  |
| `GET`    | `/trips/{id}/category-summary`  | Get category-wise breakdown  |
| `GET`    | `/trips/{id}/budget-status`     | Get budget status            |
| `GET`    | `/trips/{id}/top-category`      | Get top spending category    |
| `GET`    | `/trips/{id}/dashboard`         | Get full trip dashboard      |

### Expenses

| Method   | Endpoint           | Description             |
|----------|--------------------|-------------------------|
| `GET`    | `/expenses`        | Get all expenses        |
| `GET`    | `/expenses/{id}`   | Get expense by ID       |
| `POST`   | `/expenses`        | Create a new expense    |
| `PUT`    | `/expenses/{id}`   | Update an expense       |
| `DELETE` | `/expenses/{id}`   | Delete an expense       |

---

## 🚀 Getting Started

### Prerequisites

- **Java 17** or higher
- **Maven 3.8+**
- **MySQL 8.0+**

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/Prakash123-crypto/Expense_Tracker.git
   cd Expense_Tracker
   ```

2. **Create the MySQL database**
   ```sql
   CREATE DATABASE travel_expense_tracker;
   ```

3. **Configure database credentials**

   Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/travel_expense_tracker
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

5. **Access the application**
   - **Web UI**: [http://localhost:8080](http://localhost:8080)
   - **Swagger API Docs**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## 📸 Pages

| Page                | URL                                    |
|---------------------|----------------------------------------|
| Home                | `/`                                    |
| All Trips           | `/view/trips`                          |
| Add Trip            | `/view/trips/add`                      |
| Edit Trip           | `/view/trips/{id}/edit`                |
| Trip Expenses       | `/view/trips/{id}/expenses`            |
| Add Expense         | `/view/trips/{id}/expenses/add`        |
| Edit Expense        | `/view/trips/{id}/expenses/{eid}/edit` |
| Trip Dashboard      | `/view/trips/{id}/dashboard`           |

---

## 📄 License

This project is open source and available for learning and personal use.

---

## 👤 Author

**Prakash** — [GitHub](https://github.com/Prakash123-crypto)

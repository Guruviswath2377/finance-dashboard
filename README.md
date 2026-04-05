#Finance Dashboard Backend
##Overview
This project is a backend system for managing financial records with role-based access control. It provides APIs for handling transactions and generating dashboard-level analytics.
The system is designed with a clean architecture and focuses on clarity, maintainability, and logical data processing.
---
##Tech Stack
* Java 17
* Spring Boot
* Spring Data JPA
* H2 Database (In-Memory)
* Maven
---
##Architecture
The project follows a layered architecture:
* **Controller Layer** → Handles HTTP requests and responses
* **Service Layer** → Contains business logic and data processing
* **Repository Layer** → Handles database operations using JPA
This separation ensures maintainability and scalability.
---
##User Roles & Access Control
| Role    | Permissions                    |
| ------- | ------------------------------ |
| ADMIN   | Create, Update, Delete, View   |
| ANALYST | View records, Access analytics |
| VIEWER  | View only                      |
###Implementation
* Role is passed via request header (`role`)
* Access is validated in controller
* Unauthorized actions return **403 Forbidden**
---
##Financial Records
Each record contains:
* Amount
* Type (INCOME / EXPENSE)
* Category
* Date
* Description
---
##API Endpoints
###Records
####Create Record
POST /records
Headers:
role: ADMIN
####Get All Records
GET /records
####Update Record
PUT /records/{id}
####Delete Record
DELETE /records/{id}
---
###Dashboard APIs
####Summary
GET /dashboard/summary
Returns:
* Total Income
* Total Expense
* Net Balance
####Category-wise Summary
GET /dashboard/category
Returns totals grouped by category
---
##Business Logic
* Income and expense are calculated dynamically
* Category totals are aggregated using iteration over records
* Validation ensures amount is always positive
* Role-based restrictions enforce secure operations
---
##Assumptions
* Authentication is simplified using request headers
* H2 database is used for ease of setup
* Data is not persistent (resets on restart)
* Single-user testing environment
---
##Testing
APIs were tested using Postman.
Example:
POST http://localhost:8080/records
---
##Future Enhancements
* JWT Authentication
* Pagination and filtering
* MySQL/PostgreSQL integration
* Advanced analytics (monthly trends)
* Swagger API documentation
---
##Conclusion
This project demonstrates:
* Backend API design
* Data modeling and processing
* Role-based access control
* Clean and maintainable architecture
The focus was on building a logically structured and reliable backend system.
---

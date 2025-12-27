# Clothing Store Online Project 

## Project Overview 
This is an individual final session project for an online clothing store. The application provides functionalities for user management, product catalog, order management, and role-based access control. The project is developed using Spring Boot, PostgreSQL, Liquibase, and Docker, ensuring modular architecture, security, and maintainability.  

## Features 
- User registration, login, and profile management  
- Role-based access: ADMIN, USER, MANAGER  
- CRUD operations for products and orders  
- Secure password storage using Spring Security  
- Database migration with Liquibase  
- Unit testing with JUnit and Mockito  
- Dockerized environment for easy deployment  
---

## Technology Stack
- **Backend:** Spring Boot, Spring Data JPA, Spring Security  
- **Database:** PostgreSQL  
- **Migration:** Liquibase  
- **Mapping:** MapStruct (Entity ↔ DTO)  
- **Testing:** JUnit, Mockito  
- **Deployment:** Docker, Docker Compose  
---

## Project Architecture 
- **Controller Layer:** Handles REST API requests and responses (no business logic)  
- **Service Layer:** Contains all business logic, data processing, and validation  
- **Repository Layer:** Interacts with the database via Spring Data JPA  
- **DTOs:** Used for data transfer between client and server  
- **MapStruct:** Automatically maps Entity objects to DTOs and vice versa   
---

## Database Design
The project includes 5 main entities:  
1. **User:** Stores user information and roles  
2. **Role:** Defines user roles (ADMIN, USER, MANAGER)  
3. **Product:** Product catalog with details  
4. **Order:** Stores order information linked to users  
5. **OrderItem:** Links orders to products with quantity  

Relationships are managed with foreign keys. Many-to-many relationships between Users and Roles are implemented using a join table.  
---

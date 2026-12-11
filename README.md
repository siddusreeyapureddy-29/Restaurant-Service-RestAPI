# Restaurant Service REST API

A RESTful web application developed using Java and Spring Boot to manage restaurant-related data through REST APIs. 
The application uses a relational database with two tables to organize and maintain application data.

## 🚀 Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Postman

## ✨ Project Overview

This project demonstrates the development of RESTful web services using Spring Boot and database integration using Spring Data JPA.

The application is structured around two database tables and demonstrates backend development concepts, including entity mapping, repository operations, and REST API development.

## 📌 Key Concepts

- RESTful web service development
- Spring Boot application structure
- Database integration using MySQL
- Object Relational Mapping (ORM)
- Spring Data JPA
- Entity and repository layers
- Maven dependency management

## 📂 Project Structure

```text
restaurentservice/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ...
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## ⚙️ Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/siddusreeyapureddy-29/Restaurant-Service-RestAPI.git
```

### 2. Open the Project

Import the project into Eclipse as an existing Maven project.

### 3. Configure MySQL

Update your database configuration in `application.properties`.

Use environment variables for database credentials rather than committing passwords.

### 4. Build the Project

```bash
mvn clean install
```

### 5. Run the Application

Run the Spring Boot main application class from Eclipse.

Alternatively:

```bash
mvn spring-boot:run
```

## 🧪 API Testing

Use Postman to test the REST API endpoints.

Add the actual endpoint paths and HTTP methods to this section after documenting the controllers.

## 👨‍💻 Author

**Siddu Sai**

GitHub: https://github.com/siddusreeyapureddy-29

---

⭐ If you find this project useful, consider giving it a star!

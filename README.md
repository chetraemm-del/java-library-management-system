# Java Library Management System

A console-based Library Management System developed using Java and Maven. This project demonstrates Object-Oriented Programming (OOP), layered architecture, JSON data persistence, and exception handling.

## Overview

The Java Library Management System is designed to simplify basic library operations, including book management, member registration, and borrowing activities.

Users can manage books and members, search for books, check available books, borrow and return books, and view borrowing history through an interactive console menu.

The application also uses JSON files to store data, allowing information to remain available after the application is closed and restarted.

## Features

### 1. Book Management
- Add new books
- View all books
- Search books by title or author
- View available books
- Remove books
- Track book availability

### 2. Member Management
- Register new members
- View all registered members
- View members' borrowed books
- Remove members
- Track member borrowing activities

### 3. Borrowing Management
- Borrow available books
- Return borrowed books
- View borrowing records
- Track borrowing and returning dates
- Display borrowing status
- Limit each member to a maximum of 3 borrowed books

### 4. Data Persistence
- Save books, members, and borrowing records into JSON files
- Load existing data when the application starts
- Preserve book availability after restarting
- Restore members' borrowed books and borrowing history

### 5. Validation and Error Handling
- Validate user input
- Handle invalid menu choices and numeric input
- Prevent borrowing unavailable books
- Prevent duplicate borrowing
- Prevent removing books with borrowing history
- Prevent removing members with borrowing history or outstanding borrowed books

## Technologies Used

- **Java** — Core programming language
- **Maven** — Project and dependency management
- **Jackson Databind** — JSON serialization and deserialization
- **Jackson Java 8 Date/Time Module** — LocalDate support
- **JSON** — Local data storage
- **IntelliJ IDEA** — Development environment

## Application Menu

The application provides the following console menu:

```text
====== LIBRARY MANAGEMENT SYSTEM ======

1. Add Book
2. View All Books
3. Search Book
4. View Available Books
5. Add Member
6. View All Members
7. Borrow Book
8. Return Book
9. View Borrow Records
10. Remove Book
11. Remove Member
0. Exit
```

## Project Structure

```text
library-management-system/
├── pom.xml
└── src/
    └── main/
        ├── java/com/library/
        │   ├── app/
        │   ├── exception/
        │   ├── interfaces/
        │   ├── model/
        │   ├── repository/
        │   ├── service/
        │   └── test/
        └── resources/
```

## Architecture

The project follows a layered architecture to separate responsibilities and keep the code organized.

- **App:** Handles the console interface and user interactions.
- **Model:** Defines the core entities, including Book, Member, and BorrowRecord.
- **Service:** Contains the application's business logic.
- **Repository:** Handles saving and loading data.
- **DTO:** Transfers data between application objects and JSON storage.
- **Mapper:** Converts between model objects and DTOs.
- **Exception:** Organizes exception-related functionality.

## How to Run

### Prerequisites

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE
- Maven

### Installation

1. Clone the repository:

```bash
git clone https://github.com/chetraemm-del/java-library-management-system.git
```

2. Open the project in IntelliJ IDEA.

3. Wait for Maven to download the required dependencies.

4. Navigate to:

```text
src/main/java/com/library/app/LibraryApp.java
```

5. Run the application's `main()` method.

6. Start managing the library through the console menu.

## Learning Objectives

This project was developed to practice and improve understanding of:

- Object-Oriented Programming (OOP)
- Encapsulation and abstraction
- Java Interfaces
- Java Collections Framework
- Layered Architecture
- Service and Repository patterns
- Data Transfer Objects (DTO)
- Object Mapping
- Exception Handling
- Java LocalDate
- JSON Serialization and Deserialization
- Maven Dependency Management
- File-Based Data Persistence

## Future Improvements

- Develop a graphical user interface (GUI)
- Integrate a relational database such as MySQL
- Implement user authentication and authorization
- Add book categories
- Implement borrowing due dates and overdue tracking
- Generate library activity reports

---

**Author:** Chetra

**Project:** Java Library Management System

**Status:** Completed
# Student Management System

A console application for managing student records, built with Java, JDBC and MySQL.

## Features

- Add, view, update and delete student records
- Search a student by ID
- Input validation (required fields, email format, age 5–100)
- Unique email enforced by the database
- Parameterized queries to prevent SQL injection

## Requirements

- JDK 17 or newer
- MySQL 8
- [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)

## Setup

1. Clone or download this project.
2. Copy the Connector/J jar into the project root and rename it `mysql-connector-j.jar`.
3. Create the database: log in to MySQL and run the statements in `schema.sql`.
4. Set your database password (and `DB_USER` or `DB_URL` if yours differ from `root` and `jdbc:mysql://localhost:3306/student_db`).

Windows (PowerShell):

```powershell
$env:DB_PASSWORD="your_password"
javac -d out src/*.java
java -cp "out;mysql-connector-j.jar" Main
```

Linux / macOS:

```bash
export DB_PASSWORD="your_password"
javac -d out src/*.java
java -cp "out:mysql-connector-j.jar" Main
```

## Usage

```
1.Add  2.View all  3.Update  4.Delete  5.Search by ID  0.Exit
```

## Project structure

```
├── schema.sql
└── src
    ├── Student.java       # Model and validation
    ├── StudentDAO.java    # CRUD operations
    ├── DBConnection.java  # JDBC connection settings
    └── Main.java          # Console menu and error handling
```
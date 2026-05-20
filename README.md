# College ERP System

A minimalistic Java console application for managing college operations. Built with Core Java, JDBC, and MySQL for placement demonstration purposes.

## Features

- **Student Panel** - Add, view, update, and delete student records
- **Admin Panel** - Full CRUD for students and faculty management
- **Faculty Panel** - View students and update marks/attendance

## Tech Stack

- Java (Core)
- JDBC (Java Database Connectivity)
- MySQL

## Project Structure

```
CollegeERP/
├── src/
│   ├── Main.java                 # Entry point
│   ├── database/
│   │   └── DatabaseConnection.java   # MySQL connection utility
│   ├── student/
│   │   └── Student.java          # Student CRUD operations
│   ├── admin/
│   │   └── Admin.java            # Admin panel operations
│   └── faculty/
│   └── Faculty.java          # Faculty panel operations
├── database_setup.sql            # MySQL database setup script
└── README.md
```

## Setup

### Prerequisites

- Java JDK 8+
- MySQL Server
- MySQL JDBC Connector (mysql-connector-java)

### Database Setup

1. Open MySQL and run the setup script:
   ```sql
   source database_setup.sql
   ```

2. Update database credentials in `src/database/DatabaseConnection.java`:
   ```java
   static final String URL = "jdbc:mysql://localhost:3306/college_erp";
   static final String USER = "root";
   static final String PASSWORD = "your_password";
   ```

### Adding JDBC Driver (IntelliJ)

1. Download [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)
2. In IntelliJ: File → Project Structure → Modules → Dependencies
3. Click `+` → JARs or Directories → Select the downloaded JAR
4. Click Apply → OK

### Running the Application

1. Open project in IntelliJ IDEA
2. Run `Main.java`

## Usage

```
================================
    COLLEGE ERP SYSTEM
================================
1. Student Panel
2. Admin Panel
3. Faculty Panel
4. Exit
================================
```

## License

This project is for educational purposes.

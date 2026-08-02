# Placement Management System

Java + JDBC + MySQL console application to manage student registration, company records, and placement tracking through CRUD operations.

## Setup

1. Install MySQL and create the database by running `schema.sql`:
   ```
   mysql -u root -p < schema.sql
   ```

2. Download the MySQL Connector/J JAR file and add it to your classpath.
   https://dev.mysql.com/downloads/connector/j/

3. Update the credentials in `DBConnection.java`:
   ```java
   private static final String USER = "root";
   private static final String PASSWORD = "your_password";
   ```

4. Compile and run:
   ```
   javac -cp .:mysql-connector-j-8.x.x.jar *.java
   java -cp .:mysql-connector-j-8.x.x.jar PlacementManagementSystem
   ```
   (On Windows, use `;` instead of `:` in the classpath.)

## Features

- Add / view / delete students
- Add / view companies
- Register and track placement applications
- Update placement status (Applied, Shortlisted, Selected, Rejected)

## Files

- `PlacementManagementSystem.java` — main application with menu-driven CRUD logic
- `DBConnection.java` — JDBC connection utility
- `schema.sql` — database schema (students, companies, placements tables)

# Java + MySQL Student Management System

A command-line Java application connected to MySQL using JDBC. It demonstrates database connectivity, prepared statements, CRUD operations, and transaction handling.

## Features
- Add a student record
- View all student records
- Search by student ID
- Update student details
- Delete a student record
- Record create/update/delete actions in an audit table
- Use JDBC `PreparedStatement` for parameterized SQL
- Use JDBC transactions with `commit()` and `rollback()`

## Technologies
- Java 8 or later
- MySQL 8+
- JDBC
- MySQL Connector/J

## Project structure
```text
Java-MySQL-Management-System/
├── src/
│   ├── DBConnection.java
│   ├── Student.java
│   ├── StudentDAO.java
│   └── StudentManagementSystem.java
├── database/
│   └── schema.sql
├── README.md
└── .gitignore
```

## 1. Set up MySQL
1. Install and start MySQL Server.
2. Open MySQL Workbench or the MySQL command line.
3. Run the script in `database/schema.sql`.
4. This creates the `student_management` database and required tables.

## 2. Configure database credentials
The application reads these environment variables:
- `DB_URL` (default: `jdbc:mysql://localhost:3306/student_management`)
- `DB_USER` (default: `root`)
- `DB_PASSWORD` (default placeholder: `your_mysql_password`)

Set `DB_PASSWORD` to your own local MySQL password before running. Do not upload real passwords to GitHub.

## 3. Add MySQL JDBC driver
Download MySQL Connector/J from the official MySQL site:
https://dev.mysql.com/downloads/connector/j/

Place the downloaded JAR in a local `lib` folder in the project (do not commit the JAR unless your internship specifically requires it).

## 4. Compile and run on Windows PowerShell
From the project root, after placing the driver at `lib/mysql-connector-j.jar` (replace this with your actual JAR filename):

```powershell
javac -cp "lib/mysql-connector-j.jar" -d out src/*.java
java -cp "out;lib/mysql-connector-j.jar" StudentManagementSystem
```

## 5. Compile and run on macOS/Linux
```bash
javac -cp "lib/mysql-connector-j.jar" -d out src/*.java
java -cp "out:lib/mysql-connector-j.jar" StudentManagementSystem
```

## JDBC concepts demonstrated
- `DriverManager` and `Connection`
- `PreparedStatement`
- `ResultSet`
- `executeQuery()` and `executeUpdate()`
- `setAutoCommit(false)`
- `commit()` and `rollback()`
- try-with-resources for closing JDBC resources

## Important
This is an educational local demo. It is not intended for production use and does not implement authentication, authorization, or production-grade data protection. Keep database credentials private.

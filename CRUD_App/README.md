# CRUD App (Java + JDBC + MySQL)

A console-based CRUD Application built using Core Java, JDBC, and MySQL.  
This project performs Create, Read, Update, and Delete operations on an employee database using a simple text-based interface.

---

## Features
- Add a new employee  
- Update existing employee details  
- Delete employee records  
- View all employees  
- Search employee by ID  
- Input validation and error handling  
- Uses JDBC for database connectivity  

---

## Technologies Used
| Component | Technology 			|
|-----------|-----------------------|
| Language 	| Java (JDK 24.0.1)|
| Database 	| MySQL 				|
| Connector | MySQL JDBC Driver 	|
| IDE 		| Eclipse 				|

---

## Project Structure
```
crud_app/
│
├── src/com/crud/app/
│   ├── Jdbc_Connection.java      # Handles database connection
│   ├── Create.java               # Add new employees
│   ├── Update.java               # Update employee details
│   ├── Delete.java               # Delete employee records
│   ├── View_Employees.java       # View or search employees
│   └── MainClass.java            # Main menu and user interaction
│
├── lib/
│   └── mysql-connector-j-9.3.0.jar
│
└── README.md
```

---

## Setup Instructions

### 1. Create Database
In MySQL:
```sql
CREATE DATABASE crud_app;

USE crud_app;

CREATE TABLE EMPLOYEE (
    EMP_ID INT PRIMARY KEY AUTO_INCREMENT,
    EMP_NAME VARCHAR(100) NOT NULL,
    EMP_EMAIL VARCHAR(50) NOT NULL UNIQUE,
    EMP_CITY VARCHAR(100) NOT NULL,
    EMP_MOBILE_NO VARCHAR(10) NOT NULL UNIQUE,
    EMP_GENDER ENUM('MALE', 'FEMALE') NOT NULL,
    EMP_BLOOD_GROUP ENUM('A+','A-','B+','B-','O+','O-','AB+','AB-') NOT NULL,
    EMP_DEPT ENUM('FABRIC PREPARATION','DYEING','RINSING','FINISHING','QUALITY CONTROL','PACKING') NOT NULL,
    EMP_SALARY DOUBLE NOT NULL
) AUTO_INCREMENT = 25001;

```

### 2. Configure Database Connection
In `Jdbc_Connection.java`, edit:
```java
final String url = "jdbc:mysql://localhost:3306/crud_app";
final String username = "root";
final String password = "root";
```

### 3. Add JDBC Connector
- Download MySQL Connector/J from the official MySQL website.  
- In Eclipse:  
  Right-click project → Build Path → Configure Build Path → Libraries → Add External JARs → Select connector.jar

### 4. Run the Program
In Eclipse:
```
Right-click MainClass.java → Run As → Java Application
```

---

## Sample Console Output
```
------ Employee Management System ------
1. Add New Employee
2. Update Existing Employee
3. Delete Employee
4. View All Employees List
5. Search Employee by ID
0. Exit
Enter Your Choice:
```

Example messages:
```
Employee Added Successfully.....!
Employee Updated Successfully.....!
Employee Deleted Successfully.....!
```

---

## Files Description
| File 					| Purpose 									|
|-----------------------|-------------------------------------------|
| Jdbc_Connection.java 	| Creates and returns MySQL DB connection 	|
| Create.java 			| Inserts new employee records 				|
| Update.java 			| Updates existing employee details 		|
| Delete.java 			| Deletes employees by ID 					|
| View_Employees.java 	| Displays all employees or searches by ID 	|
| MainClass.java 		| Handles user input and main menu logic 	|

---

## Concepts Used
- Core Java (OOP, Exception Handling, Scanner class)  
- JDBC (Connection, PreparedStatement, ResultSet)  
- SQL CRUD operations  
- Modular design and best coding practices  

---

## Author
**Logesh**  
Java Developer (Core Java | JDBC | MySQL)  
Built and tested using Eclipse IDE with MySQL Database

# Employee Management System

## Overview

Employee Management System is a console-based Java application developed using JDBC and Oracle Database. The application allows users to perform CRUD (Create, Read, Update, Delete) operations on employee records through a menu-driven interface.

## Features

* Add a new employee
* Update employee details
* Fetch a specific employee by ID
* Fetch all employee records
* Delete an employee
* Database connectivity using JDBC
* Layered architecture using DAO, Service, and Model classes

## Technologies Used

* Java
* JDBC
* Oracle Database
* SQL
* Eclipse IDE

## Database Table

```sql
CREATE TABLE employee2 (
    empId NUMBER(5) PRIMARY KEY,
    empName VARCHAR2(25),
    designation VARCHAR2(20)
);
```

## Project Structure

```text
src/
├── in.kce.model
│   └── Employee.java
├── in.kce.dao
│   └── EmployeeDAO.java
├── in.kce.service
│   └── EmployeeService.java
├── in.kce.util
│   └── DBUtil.java
└── in.kce.main
    └── TestEmployee.java
```

## Operations

### Store Employee

Insert a new employee record into the database.

### Update Employee

Modify employee name and designation using employee ID.

### Fetch One Employee

Retrieve details of a specific employee.

### Fetch All Employees

Display all employee records available in the database.

### Delete Employee

Remove an employee record using employee ID.

## Sample Menu

Employee Management
1. Store Employee
2. Update Employee
3. Fetch One Employee
4. Fetch All Employee
5. Delete Employee
```

## Learning Outcomes

* JDBC connectivity
* PreparedStatement usage
* CRUD operations
* Oracle Database integration
* DAO Design Pattern
* Exception Handling in Java

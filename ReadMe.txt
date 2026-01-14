 PROIJECT STRUCTURE:
EmployeeManagementSystem
 └── src
     ├── com.ems.model     // Employee POJO class
     ├── com.ems.dao       // DAO layer with CRUD operations
     ├── com.ems.util      // Database connection utility
     └── com.ems.main      // Main class (application entry point)

1.) CREATE DATABASE:
 CREATE DATABASE employeedb;
USE employeedb;

2.)Create Table:
CREATE TABLE employee (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    salary DOUBLE
);


--How to Run the Project

Clone or download the repository

Open the project in Eclipse

Add MySQL Connector/J to the project build path

Update database credentials in DBConnection.java

Run Main.java
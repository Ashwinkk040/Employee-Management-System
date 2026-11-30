-- MySQL reference schema (Hibernate also creates the table automatically)
CREATE DATABASE IF NOT EXISTS employeedb;
USE employeedb;

CREATE TABLE IF NOT EXISTS Employee (
    Empno   INT            NOT NULL AUTO_INCREMENT PRIMARY KEY,
    EmpName VARCHAR(100)   NOT NULL,
    DoJ     DATE           NOT NULL,
    Gender  VARCHAR(10)    NOT NULL,
    Bsalary DECIMAL(12, 2) NOT NULL CHECK (Bsalary > 0)
);

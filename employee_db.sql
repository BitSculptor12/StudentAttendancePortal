-- Database setup script
CREATE DATABASE company;
USE company;

CREATE TABLE employee (
  EmpID INT PRIMARY KEY,
  Name VARCHAR(50),
  Salary DOUBLE
);

INSERT INTO employee VALUES (101, 'John Doe', 50000);
INSERT INTO employee VALUES (102, 'Alice Smith', 55000);
INSERT INTO employee VALUES (103, 'Bob Johnson', 60000);
INSERT INTO employee VALUES (104, 'David Clark', 62000);

-- Database setup script
CREATE DATABASE school;
USE school;

CREATE TABLE attendance (
  ID INT AUTO_INCREMENT PRIMARY KEY,
  StudentID VARCHAR(20),
  Date DATE,
  Status VARCHAR(10)
);

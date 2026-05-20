-- College ERP Database Setup
-- Run this script in MySQL before running the application

CREATE DATABASE IF NOT EXISTS college_erp;
USE college_erp;

-- Students Table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    attendance INT DEFAULT 0,
    marks INT DEFAULT 0
);

-- Faculty Table
CREATE TABLE IF NOT EXISTS faculty (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    designation VARCHAR(100) NOT NULL
);

-- Sample Data (Optional)
INSERT INTO students(name, department, attendance, marks) VALUES
('Rahul Kumar', 'Computer Science', 85, 90),
('Priya Sharma', 'Electronics', 90, 88),
('Amit Patel', 'Mechanical', 78, 75);

INSERT INTO faculty(name, department, designation) VALUES
('Dr. Suresh Singh', 'Computer Science', 'Professor'),
('Dr. Meena Gupta', 'Electronics', 'Associate Professor');

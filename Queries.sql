-- Task 1 – Student Management Database
-- Create database
CREATE DATABASE student_db;

-- Select database
USE student_db;

-- Create students table
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    department VARCHAR(50),
    age INT,
    marks DECIMAL(5,2)
);

-- Insert 10 student records
INSERT INTO students
(student_name, email, department, age, marks)
VALUES
('Hari', 'hari@gmail.com', 'CSE', 21, 85.50),
('Ravi', 'ravi@gmail.com', 'ECE', 20, 78.50),
('Priya', 'priya@gmail.com', 'CSE', 21, 92.00),
('Kumar', 'kumar@gmail.com', 'EEE', 22, 75.00),
('Shahida', 'shahida@gmail.com', 'IT', 20, 88.50),
('Jeevan', 'jeevan@gmail.com', 'CSE', 21, 81.00),
('Sheshadri', 'sheshadri@gmail.com', 'MECH', 22, 72.50),
('Rajesh', 'rajesh@gmail.com', 'ECE', 20, 90.00),
('Anil', 'anil@gmail.com', 'IT', 21, 83.50),
('Sneha', 'sneha@gmail.com', 'CSE', 20, 95.00);

-- Display all student records
SELECT * FROM students;

-- Task 2 – Employee Management Database

-- Create database
CREATE DATABASE company_db;

-- Select database
USE company_db;

-- Create employees table
CREATE TABLE employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DECIMAL(10,2),
    joining_date DATE
);

-- Insert 10 employee records
INSERT INTO employees
(employee_name, designation, department, salary, joining_date)
VALUES
('Hari', 'Software Developer', 'IT', 45000.00, '2024-01-15'),
('Ravi', 'Team Leader', 'IT', 65000.00, '2022-06-10'),
('Priya', 'HR Manager', 'HR', 55000.00, '2021-03-20'),
('Kumar', 'Accountant', 'Finance', 40000.00, '2023-07-12'),
('Shahida', 'Web Developer', 'IT', 42000.00, '2024-02-01'),
('Jeevan', 'Data Analyst', 'Analytics', 50000.00, '2022-11-18'),
('Anil', 'Sales Executive', 'Sales', 35000.00, '2023-05-25'),
('Sneha', 'UI Designer', 'Design', 38000.00, '2024-04-08'),
('Rajesh', 'Project Manager', 'IT', 75000.00, '2020-09-15'),
('Divya', 'Tester', 'IT', 39000.00, '2023-12-01');

-- Display all employee information
SELECT * FROM employees;

-- Task 3 – Product Inventory Database

-- Create database
CREATE DATABASE inventory_db;

-- Select database
USE inventory_db;

-- Create products table
CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    quantity INT,
    supplier VARCHAR(100)
);

-- Insert 10 product records
INSERT INTO products
(product_name, category, price, quantity, supplier)
VALUES
('Laptop', 'Electronics', 55000.00, 10, 'Dell'),
('Mobile', 'Electronics', 25000.00, 20, 'Samsung'),
('Keyboard', 'Accessories', 1200.00, 50, 'Logitech'),
('Mouse', 'Accessories', 600.00, 40, 'HP'),
('Monitor', 'Electronics', 12000.00, 15, 'LG'),
('Chair', 'Furniture', 5000.00, 12, 'Godrej'),
('Table', 'Furniture', 8000.00, 8, 'Nilkamal'),
('Headphones', 'Accessories', 1800.00, 30, 'Sony'),
('Printer', 'Electronics', 15000.00, 5, 'Canon'),
('USB Drive', 'Storage', 700.00, 60, 'SanDisk');

-- Display all products
SELECT * FROM products;

-- Display product names and prices only
SELECT product_name, price
FROM products;

-- Task 4 – Hospital Management Database

-- Create database
CREATE DATABASE hospital_db;

-- Select database
USE hospital_db;

-- Create patients table
CREATE TABLE patients (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_name VARCHAR(100),
    age INT,
    gender VARCHAR(20),
    disease VARCHAR(100),
    doctor_name VARCHAR(100),
    admission_date DATE
);

-- Insert 10 patient records
INSERT INTO patients
(patient_name, age, gender, disease, doctor_name, admission_date)
VALUES
('Hari', 21, 'Male', 'Fever', 'Dr. Kumar', '2026-12-01'),
('Ravi', 35, 'Male', 'Diabetes', 'Dr. Priya', '2026-12-02'),
('Priya', 28, 'Female', 'Migraine', 'Dr. Anil', '2026-12-03'),
('Shahida', 24, 'Female', 'Cold', 'Dr. Kumar', '2026-12-03'),
('Kumar', 45, 'Male', 'Blood Pressure', 'Dr. Priya', '2026-12-04'),
('Sneha', 32, 'Female', 'Asthma', 'Dr. Anil', '2026-12-04'),
('Jeevan', 26, 'Male', 'Malaria', 'Dr. Kumar', '2026-12-05'),
('Divya', 40, 'Female', 'Thyroid', 'Dr. Priya', '2026-12-05'),
('Rajesh', 50, 'Male', 'Arthritis', 'Dr. Anil', '2026-12-06'),
('Anil', 30, 'Male', 'Food Poisoning', 'Dr. Kumar', '2026-12-06');

-- Display all patient details
SELECT * FROM patients;

-- Display patient names and diseases only
SELECT patient_name, disease
FROM patients;

-- Task 5 – Library Management Database

-- Create database
CREATE DATABASE library_db;

-- Select database
USE library_db;

-- Create books table
CREATE TABLE books (
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    book_name VARCHAR(150),
    author VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    available_copies INT
);

-- Insert 10 book records
INSERT INTO books
(book_name, author, category, price, available_copies)
VALUES
('Java Programming', 'James Gosling', 'Programming', 650.00, 10),
('Python Basics', 'Mark Lutz', 'Programming', 550.00, 8),
('Database Management', 'Raghu Ramakrishnan', 'Database', 750.00, 5),
('Operating Systems', 'Galvin', 'Computer Science', 800.00, 6),
('Data Structures', 'Mark Allen Weiss', 'Programming', 600.00, 12),
('Computer Networks', 'Andrew Tanenbaum', 'Computer Science', 900.00, 4),
('SQL Fundamentals', 'John J. Patrick', 'Database', 450.00, 9),
('Rich Dad Poor Dad', 'Robert Kiyosaki', 'Finance', 350.00, 15),
('Atomic Habits', 'James Clear', 'Self Help', 500.00, 7),
('Clean Code', 'Robert C. Martin', 'Programming', 950.00, 3);

-- Display all books
SELECT * FROM books;

-- Display books belonging to a particular category
SELECT *
FROM books
WHERE category = 'Programming';


-- Task 6 – Student Marks Analysis

-- Select database
USE student_db;

-- 1. Display students who scored more than 80 marks
SELECT *
FROM students
WHERE marks > 80;

-- 2. Display students whose age is between 18 and 22
SELECT *
FROM students
WHERE age BETWEEN 18 AND 22;

-- 3. Display students belonging to the CSE department
SELECT *
FROM students
WHERE department = 'CSE';

-- 4. Display students who scored between 60 and 90
SELECT *
FROM students
WHERE marks BETWEEN 60 AND 90;

-- 5. Display students whose names start with 'A'
SELECT *
FROM students
WHERE student_name LIKE 'A%';


-- Task 7 – Employee Salary Filtering

-- Select database
USE company_db;

-- 1. Display employees earning more than Rs.40,000
SELECT *
FROM employees
WHERE salary > 40000;

-- 2. Display employees working in the IT department
SELECT *
FROM employees
WHERE department = 'IT';

-- 3. Display employees whose salary is between Rs.30,000 and Rs.60,000
SELECT *
FROM employees
WHERE salary BETWEEN 30000 AND 60000;

-- 4. Display employees belonging to HR or Finance
SELECT *
FROM employees
WHERE department IN ('HR', 'Finance');

-- 5. Display employees who joined after 2024-01-01
SELECT *
FROM employees
WHERE joining_date > '2024-01-01';


-- Task 8 – Product Search System

-- Select database
USE inventory_db;

-- 1. Display products costing more than Rs.1,000
SELECT *
FROM products
WHERE price > 1000;

-- 2. Display products with quantity below 10
SELECT *
FROM products
WHERE quantity < 10;

-- 3. Display products belonging to Electronics or Furniture
SELECT *
FROM products
WHERE category IN ('Electronics', 'Furniture');

-- 4. Display products whose names contain the word 'Phone'
SELECT *
FROM products
WHERE product_name LIKE '%Phone%';

-- 5. Display products with prices between Rs.500 and Rs.5,000
SELECT *
FROM products
WHERE price BETWEEN 500 AND 5000;

-- Task 9 – Hospital Patient Search
USE hospital_db;

-- 1. Display patients above 50 years of age
SELECT *
FROM patients
WHERE age > 50;

-- 2. Display all female patients
SELECT *
FROM patients
WHERE gender = 'Female';

-- 3. Display patients suffering from Diabetes
SELECT *
FROM patients
WHERE disease = 'Diabetes';

-- 4. Display patients admitted between two given dates
SELECT *
FROM patients
WHERE admission_date BETWEEN '2025-01-01' AND '2025-12-31';

-- 5. Display patients whose doctor name starts with 'Dr. S'
SELECT *
FROM patients
WHERE doctor_name LIKE 'Dr. S%';

-- Task 10 – Library Book Search
USE library_db;

-- 1. Display books costing less than Rs.500
SELECT *
FROM books
WHERE price < 500;

-- 2. Display books with more than 5 available copies
SELECT *
FROM books
WHERE available_copies > 5;

-- 3. Display books belonging to Science or Programming categories
SELECT *
FROM books
WHERE category IN ('Science', 'Programming');

-- 4. Display books written by a particular author
SELECT *
FROM books
WHERE author = 'James Gosling';

-- 5. Display books whose names contain 'Java'
SELECT *
FROM books
WHERE book_name LIKE '%Java%';

-- Task 11 – Employee Salary Sorting
USE company_db;

-- 1. Display employees in ascending order of salary
SELECT *
FROM employees
ORDER BY salary ASC;

-- 2. Display employees in descending order of salary
SELECT *
FROM employees
ORDER BY salary DESC;

-- 3. Display the top 5 highest-paid employees
SELECT *
FROM employees
ORDER BY salary DESC
LIMIT 5;

-- 4. Display employees alphabetically by name
SELECT *
FROM employees
ORDER BY employee_name ASC;

-- 5. Display employees based on joining date, newest first
SELECT *
FROM employees
ORDER BY joining_date DESC;

-- Task 12 – Product Price Management
USE inventory_db;

-- 1. Increase the price of all products by 10%
UPDATE products
SET price = price * 1.10;

-- 2. Update the quantity of a particular product
UPDATE products
SET quantity = 25
WHERE product_id = 1;

-- 3. Change the category of a product
UPDATE products
SET category = 'Electronics'
WHERE product_id = 2;

-- 4. Delete products whose quantity is zero
DELETE FROM products
WHERE quantity = 0;

-- 5. Display all products sorted by price
SELECT *
FROM products
ORDER BY price ASC;


-- Task 13 – Student Record Modification
USE student_db;

-- 1. Update marks of a student using student ID
UPDATE students
SET marks = 90
WHERE student_id = 1;

-- 2. Change a student's department
UPDATE students
SET department = 'CSE'
WHERE student_id = 2;

-- 3. Delete a student record using student ID
DELETE FROM students
WHERE student_id = 10;

-- 4. Update all students' marks by adding 5 bonus marks
UPDATE students
SET marks = marks + 5;

-- 5. Display students sorted by marks in descending order
SELECT *
FROM students
ORDER BY marks DESC;


-- Task 14 – Patient Record Management
USE hospital_db;

-- 1. Update a patient's doctor name
UPDATE patients
SET doctor_name = 'Dr. Suresh'
WHERE patient_id = 1;

-- 2. Change the disease information of a patient
UPDATE patients
SET disease = 'Diabetes'
WHERE patient_id = 2;

-- 3. Delete a discharged patient's record
DELETE FROM patients
WHERE patient_id = 10;

-- 4. Update the admission date of a patient
UPDATE patients
SET admission_date = '2025-12-01'
WHERE patient_id = 3;

-- 5. Display patients sorted by admission date
SELECT *
FROM patients
ORDER BY admission_date ASC;


-- Task 15 – Library Book Maintenance
USE library_db;

-- 1. Increase the price of books by 5%
UPDATE books
SET price = price * 1.05;

-- 2. Update available copies after receiving new stock
UPDATE books
SET available_copies = available_copies + 10
WHERE book_id = 1;

-- 3. Change the category of a book
UPDATE books
SET category = 'Science'
WHERE book_id = 2;

-- 4. Delete a book using its ID
DELETE FROM books
WHERE book_id = 10;

-- 5. Display the 3 most expensive books
SELECT *
FROM books
ORDER BY price DESC
LIMIT 3;


-- Task 16 – Student Performance Analysis
USE student_db;

-- 1. Find the total number of students
SELECT COUNT(*) AS total_students
FROM students;

-- 2. Calculate the average marks
SELECT AVG(marks) AS average_marks
FROM students;

-- 3. Find the highest marks
SELECT MAX(marks) AS highest_marks
FROM students;

-- 4. Find the lowest marks
SELECT MIN(marks) AS lowest_marks
FROM students;

-- 5. Calculate the total marks of all students
SELECT SUM(marks) AS total_marks
FROM students;

-- 6. Count students department-wise
SELECT department, COUNT(*) AS total_students
FROM students
GROUP BY department;

-- 7. Find the average marks department-wise
SELECT department, AVG(marks) AS average_marks
FROM students
GROUP BY department;



-- Task 17 – Employee Salary Analysis
USE company_db;

-- 1. Find the total salary paid to employees
SELECT SUM(salary) AS total_salary
FROM employees;

-- 2. Calculate the average salary
SELECT AVG(salary) AS average_salary
FROM employees;

-- 3. Find the highest salary
SELECT MAX(salary) AS highest_salary
FROM employees;

-- 4. Find the lowest salary
SELECT MIN(salary) AS lowest_salary
FROM employees;

-- 5. Count employees in each department
SELECT department, COUNT(*) AS total_employees
FROM employees
GROUP BY department;

-- 6. Calculate department-wise average salary
SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department;

-- 7. Display departments where average salary is greater than Rs.40,000
SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department
HAVING AVG(salary) > 40000;


-- Task 18 – Product Stock Analysis
USE inventory_db;

-- 1. Count the total products
SELECT COUNT(*) AS total_products
FROM products;

-- 2. Calculate the total stock quantity
SELECT SUM(quantity) AS total_stock
FROM products;

-- 3. Find the highest-priced product
SELECT MAX(price) AS highest_price
FROM products;

-- 4. Find the lowest-priced product
SELECT MIN(price) AS lowest_price
FROM products;

-- 5. Calculate average product price
SELECT AVG(price) AS average_price
FROM products;

-- 6. Find total stock quantity category-wise
SELECT category, SUM(quantity) AS total_stock
FROM products
GROUP BY category;

-- 7. Display categories containing more than 3 products
SELECT category, COUNT(*) AS total_products
FROM products
GROUP BY category
HAVING COUNT(*) > 3;


-- Task 19 – Hospital Statistics
USE hospital_db;

-- 1. Count total patients
SELECT COUNT(*) AS total_patients
FROM patients;

-- 2. Find the average patient age
SELECT AVG(age) AS average_age
FROM patients;

-- 3. Find the oldest patient
SELECT MAX(age) AS oldest_patient_age
FROM patients;

-- 4. Find the youngest patient
SELECT MIN(age) AS youngest_patient_age
FROM patients;

-- 5. Count patients disease-wise
SELECT disease, COUNT(*) AS total_patients
FROM patients
GROUP BY disease;

-- 6. Count patients doctor-wise
SELECT doctor_name, COUNT(*) AS total_patients
FROM patients
GROUP BY doctor_name;

-- 7. Display doctors treating more than 2 patients
SELECT doctor_name, COUNT(*) AS total_patients
FROM patients
GROUP BY doctor_name
HAVING COUNT(*) > 2;


-- Task 20 – Library Statistics
USE library_db;

-- 1. Count the total number of books
SELECT COUNT(*) AS total_books
FROM books;

-- 2. Calculate the average book price
SELECT AVG(price) AS average_price
FROM books;

-- 3. Find the most expensive book
SELECT MAX(price) AS highest_price
FROM books;

-- 4. Find the cheapest book
SELECT MIN(price) AS lowest_price
FROM books;

-- 5. Calculate total available copies
SELECT SUM(available_copies) AS total_available_copies
FROM books;

-- 6. Count books category-wise
SELECT category, COUNT(*) AS total_books
FROM books
GROUP BY category;

-- 7. Display categories having more than 2 books
SELECT category, COUNT(*) AS total_books
FROM books
GROUP BY category
HAVING COUNT(*) > 2;

-- Task 21 – College Department and Student Management

CREATE DATABASE college_department_db;
USE college_department_db;

-- Create departments table
CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100)
);

-- Create students table
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    department_id INT,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- 1. Display students with their department names
SELECT s.student_id, s.student_name, d.department_name
FROM students s
INNER JOIN departments d
ON s.department_id = d.department_id;

-- 2. Display all departments, including those without students
SELECT d.department_id, d.department_name, s.student_name
FROM departments d
LEFT JOIN students s
ON d.department_id = s.department_id;

-- 3. Display students belonging to the CSE department
SELECT s.student_id, s.student_name, d.department_name
FROM students s
INNER JOIN departments d
ON s.department_id = d.department_id
WHERE d.department_name = 'CSE';

-- 4. Display departments with their student counts
SELECT d.department_id, d.department_name,
       COUNT(s.student_id) AS total_students
FROM departments d
LEFT JOIN students s
ON d.department_id = s.department_id
GROUP BY d.department_id, d.department_name;

-- 5. Display students who are not assigned to any department
SELECT *
FROM students
WHERE department_id IS NULL;


-- Task 22 – Company Department and Employee Management

CREATE DATABASE company_department_db;
USE company_department_db;

-- Create departments table
CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100),
    location VARCHAR(100)
);

-- Create employees table
CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    salary DECIMAL(10,2),
    department_id INT,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- 1. Display employee names with department names
SELECT e.employee_name, d.department_name
FROM employees e
INNER JOIN departments d
ON e.department_id = d.department_id;

-- 2. Display employees working in Bengaluru
SELECT e.employee_id, e.employee_name, d.location
FROM employees e
INNER JOIN departments d
ON e.department_id = d.department_id
WHERE d.location = 'Bengaluru';

-- 3. Display all departments and their employees
SELECT d.department_name, e.employee_name
FROM departments d
LEFT JOIN employees e
ON d.department_id = e.department_id;

-- 4. Find the average salary of each department
SELECT d.department_name, AVG(e.salary) AS average_salary
FROM departments d
INNER JOIN employees e
ON d.department_id = e.department_id
GROUP BY d.department_id, d.department_name;

-- 5. Display departments without employees
SELECT d.department_id, d.department_name
FROM departments d
LEFT JOIN employees e
ON d.department_id = e.department_id
WHERE e.employee_id IS NULL;


-- Task 23 – Customer and Order Management

CREATE DATABASE customer_order_db;
USE customer_order_db;

-- Create customers table
CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    city VARCHAR(50)
);

-- Create orders table
CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    total_amount DECIMAL(10,2),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

-- 1. Display customer names with their order details
SELECT c.customer_name, o.order_id, o.order_date, o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;

-- 2. Display customers who have placed orders
SELECT DISTINCT c.customer_id, c.customer_name
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;

-- 3. Display customers who have never placed orders
SELECT c.customer_id, c.customer_name
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

-- 4. Calculate the total order amount for each customer
SELECT c.customer_id, c.customer_name,
       COALESCE(SUM(o.total_amount), 0) AS total_order_amount
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name;

-- 5. Display customers who placed orders above Rs.5,000
SELECT DISTINCT c.customer_id, c.customer_name
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.total_amount > 5000;


-- Task 24 – Online Shopping Product and Category Management

CREATE DATABASE shopping_category_db;
USE shopping_category_db;

-- Create categories table
CREATE TABLE categories (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(100)
);

-- Create products table
CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    price DECIMAL(10,2),
    category_id INT,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

-- 1. Display product names with category names
SELECT p.product_id, p.product_name, c.category_name
FROM products p
INNER JOIN categories c
ON p.category_id = c.category_id;

-- 2. Display products belonging to Electronics
SELECT p.product_id, p.product_name, p.price
FROM products p
INNER JOIN categories c
ON p.category_id = c.category_id
WHERE c.category_name = 'Electronics';

-- 3. Display categories with their product counts
SELECT c.category_id, c.category_name,
       COUNT(p.product_id) AS total_products
FROM categories c
LEFT JOIN products p
ON c.category_id = p.category_id
GROUP BY c.category_id, c.category_name;

-- 4. Display categories without products
SELECT c.category_id, c.category_name
FROM categories c
LEFT JOIN products p
ON c.category_id = p.category_id
WHERE p.product_id IS NULL;

-- 5. Find the highest-priced product in each category
SELECT c.category_name, p.product_name, p.price
FROM products p
INNER JOIN categories c
ON p.category_id = c.category_id
WHERE p.price = (
    SELECT MAX(p2.price)
    FROM products p2
    WHERE p2.category_id = p.category_id
);


-- Task 25 – Hospital Doctor and Appointment Management

CREATE DATABASE hospital_appointment_db;
USE hospital_appointment_db;

-- Create doctors table
CREATE TABLE doctors (
    doctor_id INT PRIMARY KEY,
    doctor_name VARCHAR(100),
    specialization VARCHAR(100)
);

-- Create appointments table
CREATE TABLE appointments (
    appointment_id INT PRIMARY KEY,
    doctor_id INT,
    patient_name VARCHAR(100),
    appointment_date DATE,
    consultation_fee DECIMAL(10,2),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
);

-- 1. Display doctor names with appointment details
SELECT d.doctor_name, a.appointment_id, a.patient_name,
       a.appointment_date, a.consultation_fee
FROM doctors d
INNER JOIN appointments a
ON d.doctor_id = a.doctor_id;

-- 2. Display appointments for a particular doctor
SELECT d.doctor_name, a.*
FROM doctors d
INNER JOIN appointments a
ON d.doctor_id = a.doctor_id
WHERE d.doctor_id = 1;

-- 3. Count appointments for each doctor
SELECT d.doctor_id, d.doctor_name,
       COUNT(a.appointment_id) AS total_appointments
FROM doctors d
LEFT JOIN appointments a
ON d.doctor_id = a.doctor_id
GROUP BY d.doctor_id, d.doctor_name;

-- 4. Calculate total consultation fees collected by each doctor
SELECT d.doctor_id, d.doctor_name,
       COALESCE(SUM(a.consultation_fee), 0) AS total_fees
FROM doctors d
LEFT JOIN appointments a
ON d.doctor_id = a.doctor_id
GROUP BY d.doctor_id, d.doctor_name;

-- 5. Display doctors who have no appointments
SELECT d.doctor_id, d.doctor_name
FROM doctors d
LEFT JOIN appointments a
ON d.doctor_id = a.doctor_id
WHERE a.appointment_id IS NULL;


-- Task 26 – Employee Salary Comparison
USE company_db;

-- 1. Display employees earning more than the average salary
SELECT *
FROM employees
WHERE salary > (
    SELECT AVG(salary)
    FROM employees
);

-- 2. Display the employee receiving the highest salary
SELECT *
FROM employees
WHERE salary = (
    SELECT MAX(salary)
    FROM employees
);

-- 3. Display employees earning the second-highest distinct salary
SELECT *
FROM employees
WHERE salary = (
    SELECT MAX(salary)
    FROM employees
    WHERE salary < (
        SELECT MAX(salary)
        FROM employees
    )
);

-- 4. Display employees earning the same salary as a particular employee
SELECT *
FROM employees
WHERE salary = (
    SELECT salary
    FROM employees
    WHERE employee_id = 1
);

-- 5. Display employees earning more than their department's average salary
SELECT *
FROM employees e
WHERE salary > (
    SELECT AVG(e2.salary)
    FROM employees e2
    WHERE e2.department = e.department
);


-- Task 27 – Student Ranking Analysis
USE student_db;

-- 1. Display the student with the highest marks
SELECT *
FROM students
WHERE marks = (
    SELECT MAX(marks)
    FROM students
);

-- 2. Display students scoring above average marks
SELECT *
FROM students
WHERE marks > (
    SELECT AVG(marks)
    FROM students
);

-- 3. Find the second-highest distinct marks
SELECT MAX(marks) AS second_highest_marks
FROM students
WHERE marks < (
    SELECT MAX(marks)
    FROM students
);

-- 4. Display students having marks equal to the highest marks in their department
SELECT *
FROM students s
WHERE marks = (
    SELECT MAX(s2.marks)
    FROM students s2
    WHERE s2.department = s.department
);

-- 5. Display departments having an average score above the overall student average
SELECT department, AVG(marks) AS average_marks
FROM students
GROUP BY department
HAVING AVG(marks) > (
    SELECT AVG(marks)
    FROM students
);


-- Task 28 – Customer Purchase Analysis
USE customer_order_db;

-- 1. Display customers whose total purchases exceed Rs.10,000
SELECT c.customer_id, c.customer_name,
       SUM(o.total_amount) AS total_purchases
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING SUM(o.total_amount) > 10000;

-- 2. Find the customer who placed the highest-value order
SELECT c.customer_id, c.customer_name,
       o.order_id, o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.total_amount = (
    SELECT MAX(total_amount)
    FROM orders
);

-- 3. Display customers who placed more than 3 orders
SELECT c.customer_id, c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(o.order_id) > 3;

-- 4. Display customers whose total purchase amount is above the average customer purchase amount
SELECT c.customer_id, c.customer_name,
       SUM(o.total_amount) AS total_purchases
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING SUM(o.total_amount) > (
    SELECT AVG(customer_total)
    FROM (
        SELECT SUM(total_amount) AS customer_total
        FROM orders
        GROUP BY customer_id
    ) AS customer_totals
);

-- 5. Find customers who have not placed any orders
SELECT c.customer_id, c.customer_name
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;



-- Task 29 – Database Constraints and Integrity

CREATE DATABASE employee_constraints_db;
USE employee_constraints_db;

-- Create departments table
CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100)
);

-- Insert department records
INSERT INTO departments VALUES
(1, 'CSE'),
(2, 'ECE'),
(3, 'IT');

-- Create employee_details table with constraints
CREATE TABLE employee_details (
    employee_id INT PRIMARY KEY,
    email VARCHAR(100) UNIQUE,
    employee_name VARCHAR(100) NOT NULL,
    age INT CHECK (age >= 18),
    salary DECIMAL(10,2) DEFAULT 15000,
    department_id INT,
    FOREIGN KEY (department_id)
    REFERENCES departments(department_id)
);

-- 1. Insert valid employee records
INSERT INTO employee_details
(employee_id, email, employee_name, age, salary, department_id)
VALUES
(101, 'hari@gmail.com', 'Hari', 21, 30000, 1),
(102, 'ravi@gmail.com', 'Ravi', 22, 25000, 2),
(103, 'shahida@gmail.com', 'Shahida', 20, 28000, 1);

SELECT * FROM employee_details;

-- 2. Try inserting duplicate email addresses
-- Expected result: UNIQUE constraint violation
-- Uncomment to test

-- INSERT INTO employee_details
-- VALUES (104, 'hari@gmail.com', 'Kumar', 23, 20000, 2);

-- 3. Try inserting NULL employee names
-- Expected result: NOT NULL constraint violation
-- Uncomment to test

-- INSERT INTO employee_details
-- VALUES (105, 'anil@gmail.com', NULL, 24, 22000, 1);

-- 4. Try inserting employees below 18 years
-- Expected result: CHECK constraint violation
-- Uncomment to test

-- INSERT INTO employee_details
-- VALUES (106, 'test@gmail.com', 'Test', 16, 18000, 2);

-- 5. Insert an employee without specifying salary
INSERT INTO employee_details
(employee_id, email, employee_name, age, department_id)
VALUES
(107, 'sneha@gmail.com', 'Sneha', 21, 3);

-- Verify default salary
SELECT *
FROM employee_details
WHERE employee_id = 107;

-- 6. Try deleting a department that has employees assigned to it
-- Expected result: Foreign key constraint violation
-- Uncomment to test

-- DELETE FROM departments
-- WHERE department_id = 1;


-- Task 30 – Mini Project: Training Institute Database

CREATE DATABASE training_institute_db;
USE training_institute_db;

-- Create students table
CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    department_id INT,
    admission_date DATE
);

-- Create courses table
CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    course_fee DECIMAL(10,2),
    duration_months INT
);

-- Create trainers table
CREATE TABLE trainers (
    trainer_id INT PRIMARY KEY,
    trainer_name VARCHAR(100),
    specialization VARCHAR(100),
    salary DECIMAL(10,2)
);

-- Create enrollments table
CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    trainer_id INT,
    enrollment_date DATE,
    amount_paid DECIMAL(10,2),
    status VARCHAR(30),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id),
    FOREIGN KEY (trainer_id) REFERENCES trainers(trainer_id)
);

-- Insert 10 student records
INSERT INTO students VALUES
(1, 'Hari', 'hari@gmail.com', '9876543210', 1, '2026-01-10'),
(2, 'Ravi', 'ravi@gmail.com', '9876543211', 1, '2026-01-12'),
(3, 'Shahida', 'shahida@gmail.com', '9876543212', 2, '2026-01-15'),
(4, 'Jeevan', 'jeevan@gmail.com', '9876543213', 1, '2026-01-18'),
(5, 'Sheshadri', 'sheshadri@gmail.com', '9876543214', 2, '2026-01-20'),
(6, 'Rajesh', 'rajesh@gmail.com', '9876543215', 3, '2026-01-22'),
(7, 'Anil', 'anil@gmail.com', '9876543216', 1, '2026-01-25'),
(8, 'Sneha', 'sneha@gmail.com', '9876543217', 3, '2026-01-28'),
(9, 'Priya', 'priya@gmail.com', '9876543218', 2, '2026-02-01'),
(10, 'Kumar', 'kumar@gmail.com', '9876543219', 1, '2026-02-05');

-- Insert 5 course records
INSERT INTO courses VALUES
(101, 'Java Full Stack', 30000, 6),
(102, 'Python Full Stack', 25000, 5),
(103, 'Data Science', 35000, 8),
(104, 'Web Development', 20000, 4),
(105, 'SQL and Database', 15000, 3);

-- Insert 3 trainer records
INSERT INTO trainers VALUES
(201, 'Arun', 'Java Full Stack', 45000),
(202, 'Priya', 'Python and Data Science', 50000),
(203, 'Suresh', 'Web Development and SQL', 40000);

-- Insert 15 enrollment records
INSERT INTO enrollments VALUES
(1, 1, 101, 201, '2026-02-10', 20000, 'Pending'),
(2, 2, 101, 201, '2026-02-11', 30000, 'Completed'),
(3, 3, 102, 202, '2026-02-12', 15000, 'Pending'),
(4, 4, 101, 201, '2026-02-13', 25000, 'Pending'),
(5, 5, 103, 202, '2026-02-14', 35000, 'Completed'),
(6, 6, 104, 203, '2026-02-15', 10000, 'Pending'),
(7, 7, 101, 201, '2026-02-16', 30000, 'Completed'),
(8, 8, 105, 203, '2026-02-17', 15000, 'Completed'),
(9, 9, 102, 202, '2026-02-18', 25000, 'Completed'),
(10, 10, 101, 201, '2026-02-19', 10000, 'Pending'),
(11, 1, 103, 202, '2026-02-20', 20000, 'Pending'),
(12, 2, 104, 203, '2026-02-21', 20000, 'Completed'),
(13, 3, 105, 203, '2026-02-22', 5000, 'Pending'),
(14, 4, 102, 202, '2026-02-23', 25000, 'Completed'),
(15, 5, 101, 201, '2026-02-24', 15000, 'Pending');


-- 1. Display all students enrolled in Java Full Stack
SELECT s.student_id, s.student_name, c.course_name
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id
INNER JOIN courses c
ON e.course_id = c.course_id
WHERE c.course_name = 'Java Full Stack';


-- 2. Display student names with their course and trainer names
SELECT s.student_name, c.course_name, t.trainer_name
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id
INNER JOIN courses c
ON e.course_id = c.course_id
INNER JOIN trainers t
ON e.trainer_id = t.trainer_id;


-- 3. Calculate the total fees collected
SELECT SUM(amount_paid) AS total_fees_collected
FROM enrollments;


-- 4. Display students with pending fees
SELECT s.student_id, s.student_name, c.course_name,
       c.course_fee, e.amount_paid,
       (c.course_fee - e.amount_paid) AS pending_fee
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id
INNER JOIN courses c
ON e.course_id = c.course_id
WHERE e.amount_paid < c.course_fee;


-- 5. Find the number of students enrolled in each course
SELECT c.course_name,
       COUNT(DISTINCT e.student_id) AS total_students
FROM courses c
LEFT JOIN enrollments e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;


-- 6. Find the trainer handling the maximum number of students
SELECT t.trainer_id, t.trainer_name,
       COUNT(DISTINCT e.student_id) AS total_students
FROM trainers t
INNER JOIN enrollments e
ON t.trainer_id = e.trainer_id
GROUP BY t.trainer_id, t.trainer_name
HAVING COUNT(DISTINCT e.student_id) = (
    SELECT MAX(student_count)
    FROM (
        SELECT COUNT(DISTINCT student_id) AS student_count
        FROM enrollments
        GROUP BY trainer_id
    ) AS trainer_counts
);


-- 7. Display courses having more than 3 students
SELECT c.course_name,
       COUNT(DISTINCT e.student_id) AS total_students
FROM courses c
INNER JOIN enrollments e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(DISTINCT e.student_id) > 3;


-- 8. Display students who have not enrolled in any course
SELECT s.student_id, s.student_name
FROM students s
LEFT JOIN enrollments e
ON s.student_id = e.student_id
WHERE e.enrollment_id IS NULL;


-- 9. Calculate the total pending fee for each student
SELECT s.student_id, s.student_name,
       SUM(c.course_fee - e.amount_paid) AS total_pending_fee
FROM students s
INNER JOIN enrollments e
ON s.student_id = e.student_id
INNER JOIN courses c
ON e.course_id = c.course_id
WHERE e.amount_paid < c.course_fee
GROUP BY s.student_id, s.student_name;


-- 10. Display the course generating the highest revenue
SELECT c.course_id, c.course_name,
       SUM(e.amount_paid) AS total_revenue
FROM courses c
INNER JOIN enrollments e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING SUM(e.amount_paid) = (
    SELECT MAX(course_revenue)
    FROM (
        SELECT SUM(amount_paid) AS course_revenue
        FROM enrollments
        GROUP BY course_id
    ) AS course_revenues
);

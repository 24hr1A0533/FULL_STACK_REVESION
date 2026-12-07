CREATE DATABASE IF NOT EXISTS student_db;

USE student_db;

CREATE TABLE students(
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    department VARCHAR(50),
    age INT,
    marks DECIMAL(5,2)
);

INSERT INTO students(student_name,email,department,age,marks)
VALUES
('Kishu','kishu@gmail.com','CSE',20,89.50),
('Honey','honey@gmail.com','ECE',21,85.00),
('Ravi','ravi@gmail.com','CSE',22,78.50),
('Priya','priya@gmail.com','EEE',20,91.00),
('Arjun','arjun@gmail.com','IT',21,88.00),
('Sneha','sneha@gmail.com','CSE',20,92.50),
('Rahul','rahul@gmail.com','ECE',22,76.00),
('Keerthi','keerthi@gmail.com','IT',21,84.50),
('Varun','varun@gmail.com','EEE',20,80.00),
('Anitha','anitha@gmail.com','CSE',22,95.00);

SELECT * FROM students;

CREATE DATABASE IF NOT EXISTS company_db;

USE company_db;

CREATE TABLE employees(
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DECIMAL(10,2),
    joining_date DATE
);

INSERT INTO employees(employee_name,designation,department,salary,joining_date)
VALUES
('Kishore','Developer','IT',50000,'2024-01-10'),
('Honey','Tester','QA',42000,'2023-02-15'),
('Ravi','Manager','Admin',70000,'2022-03-20'),
('Priya','Developer','IT',52000,'2024-04-12'),
('Arjun','Analyst','Finance',48000,'2023-05-18'),
('Sneha','HR','HR',45000,'2022-06-25'),
('Rahul','Support Engineer','IT',39000,'2024-07-01'),
('Keerthi','Team Lead','IT',65000,'2021-08-10'),
('Varun','Accountant','Finance',47000,'2022-09-05'),
('Anitha','Designer','UI/UX',55000,'2023-10-15');

SELECT * FROM employees;

CREATE DATABASE IF NOT EXISTS inventory_db;

USE inventory_db;

CREATE TABLE products(
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    quantity INT,
    supplier VARCHAR(100)
);

INSERT INTO products(product_name,category,price,quantity,supplier)
VALUES
('Laptop','Electronics',65000,10,'Dell'),
('Mouse','Electronics',500,50,'Logitech'),
('Keyboard','Electronics',1200,40,'HP'),
('Fan','Home Appliance',2500,20,'Bajaj'),
('Mobile','Electronics',20000,15,'Samsung'),
('Notebook','Stationery',50,200,'Classmate'),
('Printer','Electronics',8500,8,'Canon'),
('Chair','Furniture',3000,25,'Ikea'),
('Table','Furniture',5000,12,'Ikea'),
('Monitor','Electronics',12000,18,'LG');

SELECT * FROM products;

SELECT product_name, price
FROM products;

CREATE DATABASE IF NOT EXISTS hospital_db;

USE hospital_db;

CREATE TABLE patients(
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_name VARCHAR(100),
    age INT,
    gender VARCHAR(20),
    disease VARCHAR(100),
    doctor_name VARCHAR(100),
    admission_date DATE
);

INSERT INTO patients(patient_name,age,gender,disease,doctor_name,admission_date)
VALUES
('Priya Sharma',30,'Female','Migraine','Dr. Anitha','2026-12-01'),
('Rahul Kumar',45,'Male','Diabetes','Dr. Ramesh','2026-12-02'),
('Sneha Reddy',25,'Female','Fever','Dr. Kiran','2026-12-03'),
('Arjun Rao',38,'Male','Asthma','Dr. Naveen','2026-12-04'),
('Kavya',29,'Female','Thyroid','Dr. Anitha','2026-12-05'),
('Varun',34,'Male','Hypertension','Dr. Ramesh','2026-12-06'),
('Deepika',27,'Female','Allergy','Dr. Kiran','2026-12-07'),
('Ravi Teja',41,'Male','Back Pain','Dr. Naveen','2026-12-08'),
('Anjali',23,'Female','Viral Fever','Dr. Kiran','2026-12-09'),
('Kishu',20,'Male','Cold','Dr. Anitha','2026-12-10');

SELECT * FROM patients;

SELECT patient_name, disease
FROM patients;
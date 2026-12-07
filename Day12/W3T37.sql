CREATE DATABASE college_db;

USE college_db;

CREATE TABLE departments(
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100)
);

CREATE TABLE students(
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    department_id INT,
    FOREIGN KEY(department_id) REFERENCES departments(department_id)
);

SELECT s.student_id, s.student_name, d.department_name
FROM students s
INNER JOIN departments d
ON s.department_id = d.department_id;

SELECT d.department_id, d.department_name, s.student_name
FROM departments d
LEFT JOIN students s
ON d.department_id = s.department_id;

SELECT s.student_id, s.student_name
FROM students s
INNER JOIN departments d
ON s.department_id = d.department_id
WHERE d.department_name = 'CSE';

SELECT d.department_name, COUNT(s.student_id) AS student_count
FROM departments d
LEFT JOIN students s
ON d.department_id = s.department_id
GROUP BY d.department_name;

SELECT *
FROM students
WHERE department_id IS NULL;

CREATE DATABASE company_join_db;

USE company_join_db;

CREATE TABLE departments(
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100),
    location VARCHAR(100)
);

CREATE TABLE employees(
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    salary DECIMAL(10,2),
    department_id INT,
    FOREIGN KEY(department_id) REFERENCES departments(department_id)
);

SELECT e.employee_name, d.department_name
FROM employees e
INNER JOIN departments d
ON e.department_id = d.department_id;

SELECT e.employee_name
FROM employees e
INNER JOIN departments d
ON e.department_id = d.department_id
WHERE d.location = 'Bengaluru';

SELECT d.department_name, e.employee_name
FROM departments d
LEFT JOIN employees e
ON d.department_id = e.department_id;

SELECT d.department_name, AVG(e.salary) AS average_salary
FROM departments d
LEFT JOIN employees e
ON d.department_id = e.department_id
GROUP BY d.department_name;

SELECT d.department_id, d.department_name
FROM departments d
LEFT JOIN employees e
ON d.department_id = e.department_id
WHERE e.employee_id IS NULL;

CREATE DATABASE customer_db;

USE customer_db;

CREATE TABLE customers(
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    city VARCHAR(50)
);

CREATE TABLE orders(
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    total_amount DECIMAL(10,2),
    FOREIGN KEY(customer_id) REFERENCES customers(customer_id)
);

SELECT c.customer_name, o.order_id, o.order_date, o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;

SELECT DISTINCT c.customer_name
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;

SELECT c.customer_name
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

SELECT c.customer_name, SUM(o.total_amount) AS total_order_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_name;

SELECT DISTINCT c.customer_name
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.total_amount > 5000;

CREATE DATABASE shopping_db;

USE shopping_db;

CREATE TABLE categories(
    category_id INT PRIMARY KEY,
    category_name VARCHAR(100)
);

CREATE TABLE products(
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    price DECIMAL(10,2),
    category_id INT,
    FOREIGN KEY(category_id) REFERENCES categories(category_id)
);

SELECT p.product_name, c.category_name
FROM products p
INNER JOIN categories c
ON p.category_id = c.category_id;

SELECT p.product_name
FROM products p
INNER JOIN categories c
ON p.category_id = c.category_id
WHERE c.category_name = 'Electronics';

SELECT c.category_name, COUNT(p.product_id) AS product_count
FROM categories c
LEFT JOIN products p
ON c.category_id = p.category_id
GROUP BY c.category_name;

SELECT c.category_name
FROM categories c
LEFT JOIN products p
ON c.category_id = p.category_id
WHERE p.product_id IS NULL;

SELECT c.category_name,
       MAX(p.price) AS highest_price
FROM categories c
INNER JOIN products p
ON c.category_id = p.category_id
GROUP BY c.category_name;
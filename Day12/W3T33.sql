CREATE DATABASE library_db;

USE library_db;

CREATE TABLE books(
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    book_name VARCHAR(150),
    author VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    available_copies INT
);

INSERT INTO books(book_name,author,category,price,available_copies)
VALUES
('Java Programming','James Gosling','Programming',650.00,10),
('Python Basics','Guido Van Rossum','Programming',550.00,8),
('Database Systems','Korth','Database',700.00,5),
('Data Structures','Narasimha Karumanchi','Programming',600.00,7),
('Operating Systems','Galvin','Computer Science',800.00,4),
('Computer Networks','Forouzan','Networking',750.00,6),
('The Alchemist','Paulo Coelho','Novel',400.00,12),
('Wings of Fire','A.P.J Abdul Kalam','Biography',350.00,15),
('Rich Dad Poor Dad','Robert Kiyosaki','Finance',450.00,9),
('Atomic Habits','James Clear','Self Help',500.00,11);

SELECT * FROM books;

SELECT * 
FROM books
WHERE category = 'Programming';

USE student_db;

SELECT *
FROM students
WHERE marks > 80;

SELECT *
FROM students
WHERE age BETWEEN 18 AND 22;

SELECT *
FROM students
WHERE department = 'CSE';

SELECT *
FROM students
WHERE marks BETWEEN 60 AND 90;

SELECT *
FROM students
WHERE student_name LIKE 'A%';

USE company_db;

SELECT *
FROM employees
WHERE salary > 40000;

SELECT *
FROM employees
WHERE department = 'IT';

SELECT *
FROM employees
WHERE salary BETWEEN 30000 AND 60000;

SELECT *
FROM employees
WHERE department IN ('HR','Finance');

SELECT *
FROM employees
WHERE joining_date > '2024-01-01';

USE inventory_db;

SELECT *
FROM products
WHERE price > 1000;

SELECT *
FROM products
WHERE quantity < 10;

SELECT *
FROM products
WHERE category IN ('Electronics','Furniture');

SELECT *
FROM products
WHERE product_name LIKE '%Phone%';

SELECT *
FROM products
WHERE price BETWEEN 500 AND 5000;

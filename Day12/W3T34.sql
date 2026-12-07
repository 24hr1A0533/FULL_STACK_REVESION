USE hospital_db;

SELECT *
FROM patients
WHERE age > 50;

SELECT *
FROM patients
WHERE gender = 'Female';

SELECT *
FROM patients
WHERE disease = 'Diabetes';

SELECT *
FROM patients
WHERE admission_date BETWEEN '2026-12-01' AND '2026-12-10';

SELECT *
FROM patients
WHERE doctor_name LIKE 'Dr. S%';

USE library_db;

SELECT *
FROM books
WHERE price < 500;

SELECT *
FROM books
WHERE available_copies > 5;

SELECT *
FROM books
WHERE category IN ('Science', 'Programming');

SELECT *
FROM books
WHERE author = 'James Clear';

SELECT *
FROM books
WHERE book_name LIKE '%Java%';

USE company_db;

SELECT *
FROM employees
ORDER BY salary ASC;

SELECT *
FROM employees
ORDER BY salary DESC;

SELECT *
FROM employees
ORDER BY salary DESC
LIMIT 5;

SELECT *
FROM employees
ORDER BY employee_name ASC;

SELECT *
FROM employees
ORDER BY joining_date DESC;

USE inventory_db;

UPDATE products
SET price = price * 1.10;

UPDATE products
SET quantity = 20
WHERE product_name = 'Laptop';

UPDATE products
SET category = 'Computers'
WHERE product_name = 'Laptop';

DELETE FROM products
WHERE quantity = 0;

SELECT *
FROM products
ORDER BY price ASC;
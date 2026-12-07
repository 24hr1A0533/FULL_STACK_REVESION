USE company_db;

SELECT SUM(salary) AS total_salary
FROM employees;

SELECT AVG(salary) AS average_salary
FROM employees;

SELECT MAX(salary) AS highest_salary
FROM employees;

SELECT MIN(salary) AS lowest_salary
FROM employees;

SELECT department, COUNT(*) AS employee_count
FROM employees
GROUP BY department;

SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department;

SELECT department, AVG(salary) AS average_salary
FROM employees
GROUP BY department
HAVING AVG(salary) > 40000;

USE inventory_db;

SELECT COUNT(*) AS total_products
FROM products;

SELECT SUM(quantity) AS total_stock_quantity
FROM products;

SELECT *
FROM products
WHERE price = (SELECT MAX(price) FROM products);

SELECT *
FROM products
WHERE price = (SELECT MIN(price) FROM products);

SELECT AVG(price) AS average_price
FROM products;

SELECT category, SUM(quantity) AS total_stock
FROM products
GROUP BY category;

SELECT category, COUNT(*) AS product_count
FROM products
GROUP BY category
HAVING COUNT(*) > 3;

USE hospital_db;

SELECT COUNT(*) AS total_patients
FROM patients;

SELECT AVG(age) AS average_age
FROM patients;

SELECT MAX(age) AS oldest_patient_age
FROM patients;

SELECT MIN(age) AS youngest_patient_age
FROM patients;

SELECT disease, COUNT(*) AS patient_count
FROM patients
GROUP BY disease;

SELECT doctor_name, COUNT(*) AS patient_count
FROM patients
GROUP BY doctor_name;

SELECT doctor_name, COUNT(*) AS patient_count
FROM patients
GROUP BY doctor_name
HAVING COUNT(*) > 2;

USE library_db;

SELECT COUNT(*) AS total_books
FROM books;

SELECT AVG(price) AS average_book_price
FROM books;

SELECT *
FROM books
WHERE price = (SELECT MAX(price) FROM books);

SELECT *
FROM books
WHERE price = (SELECT MIN(price) FROM books);

SELECT SUM(available_copies) AS total_available_copies
FROM books;

SELECT category, COUNT(*) AS book_count
FROM books
GROUP BY category;

SELECT category, COUNT(*) AS book_count
FROM books
GROUP BY category
HAVING COUNT(*) > 2;
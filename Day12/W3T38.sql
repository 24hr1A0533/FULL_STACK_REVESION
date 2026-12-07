CREATE DATABASE hospital_join_db;

USE hospital_join_db;

CREATE TABLE doctors(
    doctor_id INT PRIMARY KEY,
    doctor_name VARCHAR(100),
    specialization VARCHAR(100)
);

CREATE TABLE appointments(
    appointment_id INT PRIMARY KEY,
    doctor_id INT,
    patient_name VARCHAR(100),
    appointment_date DATE,
    consultation_fee DECIMAL(10,2),
    FOREIGN KEY(doctor_id) REFERENCES doctors(doctor_id)
);

SELECT d.doctor_name,
       a.appointment_id,
       a.patient_name,
       a.appointment_date,
       a.consultation_fee
FROM doctors d
INNER JOIN appointments a
ON d.doctor_id = a.doctor_id;

SELECT *
FROM appointments
WHERE doctor_id = 1;

SELECT d.doctor_name,
       COUNT(a.appointment_id) AS total_appointments
FROM doctors d
LEFT JOIN appointments a
ON d.doctor_id = a.doctor_id
GROUP BY d.doctor_name;

SELECT d.doctor_name,
       SUM(a.consultation_fee) AS total_fees
FROM doctors d
LEFT JOIN appointments a
ON d.doctor_id = a.doctor_id
GROUP BY d.doctor_name;

SELECT d.doctor_name
FROM doctors d
LEFT JOIN appointments a
ON d.doctor_id = a.doctor_id
WHERE a.appointment_id IS NULL;

USE company_db;

SELECT *
FROM employees
WHERE salary >
(
    SELECT AVG(salary)
    FROM employees
);

SELECT *
FROM employees
WHERE salary =
(
    SELECT MAX(salary)
    FROM employees
);

SELECT *
FROM employees
WHERE salary =
(
    SELECT DISTINCT salary
    FROM employees
    ORDER BY salary DESC
    LIMIT 1,1
);

SELECT *
FROM employees
WHERE salary =
(
    SELECT salary
    FROM employees
    WHERE employee_name = 'Kishore'
);

SELECT *
FROM employees e1
WHERE salary >
(
    SELECT AVG(salary)
    FROM employees e2
    WHERE e1.department = e2.department
);

USE student_db;

SELECT *
FROM students
WHERE marks =
(
    SELECT MAX(marks)
    FROM students
);

SELECT *
FROM students
WHERE marks >
(
    SELECT AVG(marks)
    FROM students
);

SELECT DISTINCT marks
FROM students
ORDER BY marks DESC
LIMIT 1,1;

SELECT *
FROM students s1
WHERE marks =
(
    SELECT MAX(marks)
    FROM students s2
    WHERE s1.department = s2.department
);

SELECT department
FROM students
GROUP BY department
HAVING AVG(marks) >
(
    SELECT AVG(marks)
    FROM students
);

USE customer_db;

SELECT c.customer_name,
       SUM(o.total_amount) AS total_purchase
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_name
HAVING SUM(o.total_amount) > 10000;

SELECT c.customer_name,
       o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.total_amount =
(
    SELECT MAX(total_amount)
    FROM orders
);

SELECT c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_name
HAVING COUNT(o.order_id) > 3;

SELECT c.customer_name,
       SUM(o.total_amount) AS total_purchase
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_name
HAVING SUM(o.total_amount) >
(
    SELECT AVG(total_purchase)
    FROM
    (
        SELECT SUM(total_amount) AS total_purchase
        FROM orders
        GROUP BY customer_id
    ) t
);

SELECT c.customer_name
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;
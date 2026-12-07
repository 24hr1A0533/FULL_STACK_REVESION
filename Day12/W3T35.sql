USE student_db;

UPDATE students
SET marks = 95
WHERE student_id = 1;

UPDATE students
SET department = 'IT'
WHERE student_id = 2;

DELETE FROM students
WHERE student_id = 10;

UPDATE students
SET marks = marks + 5;

SELECT *
FROM students
ORDER BY marks DESC;

USE hospital_db;

UPDATE patients
SET doctor_name = 'Dr. Sunil'
WHERE patient_id = 1;

UPDATE patients
SET disease = 'Hypertension'
WHERE patient_id = 2;

DELETE FROM patients
WHERE patient_id = 10;

UPDATE patients
SET admission_date = '2026-12-15'
WHERE patient_id = 3;

SELECT *
FROM patients
ORDER BY admission_date ASC;

USE library_db;

UPDATE books
SET price = price * 1.05;

UPDATE books
SET available_copies = available_copies + 10
WHERE book_id = 1;

UPDATE books
SET category = 'Technology'
WHERE book_id = 2;

DELETE FROM books
WHERE book_id = 10;

SELECT *
FROM books
ORDER BY price DESC
LIMIT 3;

USE student_db;

SELECT COUNT(*) AS total_students
FROM students;

SELECT AVG(marks) AS average_marks
FROM students;

SELECT MAX(marks) AS highest_marks
FROM students;

SELECT MIN(marks) AS lowest_marks
FROM students;

SELECT SUM(marks) AS total_marks
FROM students;

SELECT department, COUNT(*) AS student_count
FROM students
GROUP BY department;

SELECT department, AVG(marks) AS average_marks
FROM students
GROUP BY department;
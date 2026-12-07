CREATE DATABASE constraints_db;

USE constraints_db;

CREATE TABLE departments(
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100)
);

CREATE TABLE employee_details(
    employee_id INT PRIMARY KEY,
    email VARCHAR(100) UNIQUE,
    employee_name VARCHAR(100) NOT NULL,
    age INT CHECK(age >= 18),
    salary DECIMAL(10,2) DEFAULT 15000,
    department_id INT,
    FOREIGN KEY(department_id)
    REFERENCES departments(department_id)
);

INSERT INTO departments VALUES
(1,'IT'),
(2,'HR'),
(3,'Finance');

INSERT INTO employee_details
VALUES
(101,'kishu@gmail.com','Kishu',22,30000,1),
(102,'honey@gmail.com','Honey',21,25000,2);

INSERT INTO employee_details
(employee_id,email,employee_name,age,department_id)
VALUES
(103,'priya@gmail.com','Priya',23,1);

SELECT * FROM employee_details;

INSERT INTO employee_details
VALUES
(104,'kishu@gmail.com','Ravi',24,35000,1);

INSERT INTO employee_details
(employee_id,email,employee_name,age,department_id)
VALUES
(105,'test@gmail.com',NULL,20,1);

INSERT INTO employee_details
(employee_id,email,employee_name,age,department_id)
VALUES
(106,'arjun@gmail.com','Arjun',16,1);

DELETE FROM departments
WHERE department_id = 1;

CREATE DATABASE training_institute_db;

USE training_institute_db;

CREATE TABLE students(
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    department_id INT,
    admission_date DATE
);

CREATE TABLE courses(
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100),
    course_fee DECIMAL(10,2),
    duration_months INT
);

CREATE TABLE trainers(
    trainer_id INT PRIMARY KEY,
    trainer_name VARCHAR(100),
    specialization VARCHAR(100),
    salary DECIMAL(10,2)
);

CREATE TABLE enrollments(
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    trainer_id INT,
    enrollment_date DATE,
    amount_paid DECIMAL(10,2),
    status VARCHAR(30),
    FOREIGN KEY(student_id) REFERENCES students(student_id),
    FOREIGN KEY(course_id) REFERENCES courses(course_id),
    FOREIGN KEY(trainer_id) REFERENCES trainers(trainer_id)
);

INSERT INTO students VALUES
(1,'Kishu','kishu@gmail.com','9876543210',101,'2026-01-01'),
(2,'Honey','honey@gmail.com','9876543211',102,'2026-01-02'),
(3,'Ravi','ravi@gmail.com','9876543212',101,'2026-01-03'),
(4,'Priya','priya@gmail.com','9876543213',103,'2026-01-04'),
(5,'Arjun','arjun@gmail.com','9876543214',101,'2026-01-05'),
(6,'Sneha','sneha@gmail.com','9876543215',102,'2026-01-06'),
(7,'Varun','varun@gmail.com','9876543216',103,'2026-01-07'),
(8,'Keerthi','keerthi@gmail.com','9876543217',101,'2026-01-08'),
(9,'Rahul','rahul@gmail.com','9876543218',102,'2026-01-09'),
(10,'Anitha','anitha@gmail.com','9876543219',103,'2026-01-10');

INSERT INTO courses VALUES
(1,'Java Full Stack',25000,6),
(2,'Python Full Stack',22000,6),
(3,'Data Science',30000,8),
(4,'AWS Cloud',28000,4),
(5,'DevOps',26000,5);

INSERT INTO trainers VALUES
(1,'Ramesh','Java',50000),
(2,'Suresh','Python',45000),
(3,'Mahesh','Cloud',60000);

INSERT INTO enrollments VALUES
(1,1,1,1,'2026-02-01',25000,'Paid'),
(2,2,1,1,'2026-02-02',20000,'Pending'),
(3,3,2,2,'2026-02-03',22000,'Paid'),
(4,4,3,3,'2026-02-04',15000,'Pending'),
(5,5,1,1,'2026-02-05',25000,'Paid'),
(6,6,4,3,'2026-02-06',28000,'Paid'),
(7,7,5,3,'2026-02-07',20000,'Pending'),
(8,8,2,2,'2026-02-08',22000,'Paid'),
(9,9,1,1,'2026-02-09',15000,'Pending'),
(10,10,3,3,'2026-02-10',30000,'Paid'),
(11,1,4,3,'2026-02-11',28000,'Paid'),
(12,2,5,3,'2026-02-12',15000,'Pending'),
(13,3,1,1,'2026-02-13',25000,'Paid'),
(14,4,2,2,'2026-02-14',22000,'Paid'),
(15,5,3,3,'2026-02-15',20000,'Pending');

SELECT s.student_name
FROM students s
JOIN enrollments e
ON s.student_id=e.student_id
JOIN courses c
ON e.course_id=c.course_id
WHERE c.course_name='Java Full Stack';

SELECT s.student_name,c.course_name,t.trainer_name
FROM students s
JOIN enrollments e ON s.student_id=e.student_id
JOIN courses c ON e.course_id=c.course_id
JOIN trainers t ON e.trainer_id=t.trainer_id;

SELECT SUM(amount_paid) AS total_fees_collected
FROM enrollments;

SELECT DISTINCT s.student_name
FROM students s
JOIN enrollments e
ON s.student_id=e.student_id
WHERE e.status='Pending';

SELECT c.course_name,COUNT(*) AS total_students
FROM enrollments e
JOIN courses c
ON e.course_id=c.course_id
GROUP BY c.course_name;

SELECT t.trainer_name,COUNT(*) AS total_students
FROM enrollments e
JOIN trainers t
ON e.trainer_id=t.trainer_id
GROUP BY t.trainer_name
ORDER BY total_students DESC
LIMIT 1;

SELECT c.course_name,COUNT(*) AS total_students
FROM enrollments e
JOIN courses c
ON e.course_id=c.course_id
GROUP BY c.course_name
HAVING COUNT(*) > 3;

SELECT *
FROM students
WHERE student_id NOT IN
(
SELECT student_id
FROM enrollments
);

SELECT s.student_name,
(c.course_fee - e.amount_paid) AS pending_fee
FROM enrollments e
JOIN students s ON e.student_id=s.student_id
JOIN courses c ON e.course_id=c.course_id
WHERE c.course_fee > e.amount_paid;

SELECT c.course_name,
SUM(e.amount_paid) AS revenue
FROM enrollments e
JOIN courses c
ON e.course_id=c.course_id
GROUP BY c.course_name
ORDER BY revenue DESC
LIMIT 1;
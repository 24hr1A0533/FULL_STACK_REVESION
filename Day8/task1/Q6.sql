create database college_db;
use college_db;
create table students(
student_id int primary key,
student_name varchar(100),
age int,
department varchar(100),
marks double
);
insert into students values(101,"kishore",10,"cse",90.5);
select * from students where marks >75;
update students set marks=80 where id=101;

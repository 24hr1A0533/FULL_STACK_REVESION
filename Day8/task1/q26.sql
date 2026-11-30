create database company_db;
use company_db;
create table employees(
employee_id int primary key,
employee_name varchar(100),
designation varchar(50),
department varchar(30),
salary double
);
insert into employees values(101,"kishore","it","mcc",898);
select * from employees where salary>80000;
delete from employees where employee_id=101;

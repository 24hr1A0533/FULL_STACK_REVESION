create database store_db;
use store_db;
create table products(
id int primary key,
name varchar(50),
category varchar(50),
price double,
stock_qunatity double
);
insert into products values(101,"kishu","Electronic",2000,5);
select * from products where price>1000;
update products set stock_quantity=10 where id=101;
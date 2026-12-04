package com.example.food.Model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="FoodManagement")
public class FoodEntity {
@Id 
@GeneratedValue 
private Integer id;
@Column (name = "customer_name",nullable = false)
private String customerName;
@Column (nullable = false)
private String phone_number;
@Column (nullable = false)
private String food_name;
@Column (nullable = false)
private Integer quantity;
@Column (nullable = false)
private Double price;
@Column (nullable = false)
private Double total_amount;
private  String order_status;
private Date order_date;

public FoodEntity() {
}

public FoodEntity(Integer id, String customerName, String phone_number, String food_name, Integer quantity,
    Double price, Double total_amount, String order_status, Date order_date) {
  this.id = id;
  this.customerName = customerName;
  this.phone_number = phone_number;
  this.food_name = food_name;
  this.quantity = quantity;
  this.price = price;
  this.total_amount = total_amount;
  this.order_status = order_status;
  this.order_date = order_date;
}
public Integer getId() {
  return id;
}
public void setId(Integer id) {
  this.id = id;
}
public String getCustomerName() {
  return customerName;
}
public void setCustomerName(String customerName) {
  this.customerName = customerName;
}
public String getPhone_number() {
  return phone_number;
}
public void setPhone_number(String phone_number) {
  this.phone_number = phone_number;
}
public String getFood_name() {
  return food_name;
}
public void setFood_name(String food_name) {
  this.food_name = food_name;
}
public Integer getQuantity() {
  return quantity;
}
public void setQuantity(Integer quantity) {
  this.quantity = quantity;
}
public Double getPrice() {
  return price;
}
public void setPrice(Double price) {
  this.price = price;
}
public Double getTotal_amount() {
  return total_amount;
}
public void setTotal_amount(Double total_amount) {
  this.total_amount = total_amount;
}
public String getOrder_status() {
  return order_status;
}
public void setOrder_status(String order_status) {
  this.order_status = order_status;
}
public Date getOrder_date() {
  return order_date;
}
public void setOrder_date(Date order_date) {
  this.order_date = order_date;
}





  
}

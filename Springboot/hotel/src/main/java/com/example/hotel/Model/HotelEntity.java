package com.example.hotel.Model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="hotel")
public class HotelEntity {

@Id 
@GeneratedValue
private Integer id;
@Column (nullable = false)
private String  customer_name;
@Column (nullable = false)
private String phone_number;
@Column (nullable = false)
private String room_number;
private String room_type;
@Column (nullable = false)
private Date check_in_date;
@Column (nullable = false)
private Date check_out_date;
private Integer number_of_guests;
private String booking_status;
public HotelEntity(Integer id, String customer_name, String phone_number, String room_number, String room_type,
    Date check_in_date, Date check_out_date, Integer number_of_guests, String booking_status) {
  this.id = id;
  this.customer_name = customer_name;
  this.phone_number = phone_number;
  this.room_number = room_number;
  this.room_type = room_type;
  this.check_in_date = check_in_date;
  this.check_out_date = check_out_date;
  this.number_of_guests = number_of_guests;
  this.booking_status = booking_status;
}
public HotelEntity() {
}
public Integer getId() {
  return id;
}
public void setId(Integer id) {
  this.id = id;
}
public String getCustomer_name() {
  return customer_name;
}
public void setCustomer_name(String customer_name) {
  this.customer_name = customer_name;
}
public String getPhone_number() {
  return phone_number;
}
public void setPhone_number(String phone_number) {
  this.phone_number = phone_number;
}
public String getRoom_number() {
  return room_number;
}
public void setRoom_number(String room_number) {
  this.room_number = room_number;
}
public String getRoom_type() {
  return room_type;
}
public void setRoom_type(String room_type) {
  this.room_type = room_type;
}
public Date getCheck_in_date() {
  return check_in_date;
}
public void setCheck_in_date(Date check_in_date) {
  this.check_in_date = check_in_date;
}
public Date getCheck_out_date() {
  return check_out_date;
}
public void setCheck_out_date(Date check_out_date) {
  this.check_out_date = check_out_date;
}
public Integer getNumber_of_guests() {
  return number_of_guests;
}
public void setNumber_of_guests(Integer number_of_guests) {
  this.number_of_guests = number_of_guests;
}
public String getBooking_status() {
  return booking_status;
}
public void setBooking_status(String booking_status) {
  this.booking_status = booking_status;
}










  
}

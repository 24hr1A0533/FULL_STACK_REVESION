package com.example.vehical.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="vehicals")
public class VehicalEntity {
  @Id 
  @GeneratedValue 
private Integer vehicleId;	
private String vehicleName;
private String brand;
@Column (unique = true)
private String registrationNumber	;
private String vehicleCategory	;
private Double rentPerDay	;
private String fuelType	;
private Boolean availabilityStatus;
public VehicalEntity() {
}
public VehicalEntity(Integer vehicleId, String vehicleName, String brand, String registrationNumber,
    String vehicleCategory, Double rentPerDay, String fuelType, Boolean availabilityStatus) {
  this.vehicleId = vehicleId;
  this.vehicleName = vehicleName;
  this.brand = brand;
  this.registrationNumber = registrationNumber;
  this.vehicleCategory = vehicleCategory;
  this.rentPerDay = rentPerDay;
  this.fuelType = fuelType;
  this.availabilityStatus = availabilityStatus;
}
public Integer getVehicleId() {
  return vehicleId;
}
public void setVehicleId(Integer vehicleId) {
  this.vehicleId = vehicleId;
}
public String getVehicleName() {
  return vehicleName;
}
public void setVehicleName(String vehicleName) {
  this.vehicleName = vehicleName;
}
public String getBrand() {
  return brand;
}
public void setBrand(String brand) {
  this.brand = brand;
}
public String getRegistrationNumber() {
  return registrationNumber;
}
public void setRegistrationNumber(String registrationNumber) {
  this.registrationNumber = registrationNumber;
}
public String getVehicleCategory() {
  return vehicleCategory;
}
public void setVehicleCategory(String vehicleCategory) {
  this.vehicleCategory = vehicleCategory;
}
public Double getRentPerDay() {
  return rentPerDay;
}
public void setRentPerDay(Double rentPerDay) {
  this.rentPerDay = rentPerDay;
}
public String getFuelType() {
  return fuelType;
}
public void setFuelType(String fuelType) {
  this.fuelType = fuelType;
}
public Boolean getAvailabilityStatus() {
  return availabilityStatus;
}
public void setAvailabilityStatus(Boolean availabilityStatus) {
  this.availabilityStatus = availabilityStatus;
}


  
}

package com.example.conference.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="conference")
public class ConferenceEntity {

  @Id 
  @GeneratedValue 
private Integer roomId;
private String roomName	;
@Column (unique = true)
private String roomNumber	;
private String buildingName;
private Integer floorNumber	;
private Integer seatingCapacity;
private String equipmentAvailable;
private Double hourlyCharge	;
private String roomStatus;
public ConferenceEntity() {
}
public ConferenceEntity(Integer roomId, String roomName, String roomNumber, String buildingName, Integer floorNumber,
    Integer seatingCapacity, String equipmentAvailable, Double hourlyCharge, String roomStatus) {
  this.roomId = roomId;
  this.roomName = roomName;
  this.roomNumber = roomNumber;
  this.buildingName = buildingName;
  this.floorNumber = floorNumber;
  this.seatingCapacity = seatingCapacity;
  this.equipmentAvailable = equipmentAvailable;
  this.hourlyCharge = hourlyCharge;
  this.roomStatus = roomStatus;
}
public Integer getRoomId() {
  return roomId;
}
public void setRoomId(Integer roomId) {
  this.roomId = roomId;
}
public String getRoomName() {
  return roomName;
}
public void setRoomName(String roomName) {
  this.roomName = roomName;
}
public String getRoomNumber() {
  return roomNumber;
}
public void setRoomNumber(String roomNumber) {
  this.roomNumber = roomNumber;
}
public String getBuildingName() {
  return buildingName;
}
public void setBuildingName(String buildingName) {
  this.buildingName = buildingName;
}
public Integer getFloorNumber() {
  return floorNumber;
}
public void setFloorNumber(Integer floorNumber) {
  this.floorNumber = floorNumber;
}
public Integer getSeatingCapacity() {
  return seatingCapacity;
}
public void setSeatingCapacity(Integer seatingCapacity) {
  this.seatingCapacity = seatingCapacity;
}
public String getEquipmentAvailable() {
  return equipmentAvailable;
}
public void setEquipmentAvailable(String equipmentAvailable) {
  this.equipmentAvailable = equipmentAvailable;
}
public Double getHourlyCharge() {
  return hourlyCharge;
}
public void setHourlyCharge(Double hourlyCharge) {
  this.hourlyCharge = hourlyCharge;
}
public String getRoomStatus() {
  return roomStatus;
}
public void setRoomStatus(String roomStatus) {
  this.roomStatus = roomStatus;
}

  
  
}

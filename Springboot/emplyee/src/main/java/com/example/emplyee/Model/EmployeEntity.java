package com.example.emplyee.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.TableGenerator;

@Entity 
@TableGenerator (name="employee")
public class EmployeEntity {
  EmployeEntity(){

  }
  
  public EmployeEntity(int id, String name, String email, String number, String designation, String dep, double salary,
      LocalDate date) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.number = number;
    this.designation = designation;
    this.dep = dep;
    this.salary = salary;
    this.date = date;
  }

  @Id 
  @GeneratedValue 
  @Column (name="employee_id")
private int id;
  @Column (name="employee_name",nullable = false)
private String name;
  @Column (name="Employee_email",unique = false)
private String email;
private String number;
  @Column (name="designation",nullable = false)
private String designation;
  @Column (name="department",nullable = false)
private String dep;
  @Column (nullable = false)
private double salary;
  @Column (name="Date")
private LocalDate date;
  public int getId() {
    return id;
  }
  public void setId(int id) {
    this.id = id;
  }
  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }
  public String getEmail() {
    return email;
  }
  public void setEmail(String email) {
    this.email = email;
  }
  public String getNumber() {
    return number;
  }
  public void setNumber(String number) {
    this.number = number;
  }
  public String getDesignation() {
    return designation;
  }
  public void setDesignation(String designation) {
    this.designation = designation;
  }
  public String getDep() {
    return dep;
  }
  public void setDep(String dep) {
    this.dep = dep;
  }
  public double getSalary() {
    return salary;
  }
  public void setSalary(double salary) {
    this.salary = salary;
  }
  public LocalDate getDate() {
    return date;
  }
  public void setDate(LocalDate date) {
    this.date = date;
  }





  
}

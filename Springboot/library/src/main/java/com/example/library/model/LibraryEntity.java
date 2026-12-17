package com.example.library.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student")

public class LibraryEntity {
  @Id
  @GeneratedValue
  private Integer studentid;
  private String studentname;
  private Integer studentage;
  private String department;
  public LibraryEntity() {
  }
  public LibraryEntity(Integer studentid, String studentname, Integer studentage, String department) {
    this.studentid = studentid;
    this.studentname = studentname;
    this.studentage = studentage;
    this.department = department;
  }
  public Integer getStudentid() {
    return studentid;
  }
  public void setStudentid(Integer studentid) {
    this.studentid = studentid;
  }
  public String getStudentname() {
    return studentname;
  }
  public void setStudentname(String studentname) {
    this.studentname = studentname;
  }
  public Integer getStudentage() {
    return studentage;
  }
  public void setStudentage(Integer studentage) {
    this.studentage = studentage;
  }
  public String getDepartment() {
    return department;
  }
  public void setDepartment(String department) {
    this.department = department;
  }
  
  
  

}

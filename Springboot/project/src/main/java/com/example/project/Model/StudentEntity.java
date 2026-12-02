package com.example.project.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="students")
public class StudentEntity {
  @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "student_name", nullable = false)
    private String studentName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "phone_number", nullable = false, unique = true)
    private String phoneNumber;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private int year;

    @Column(name = "admission_date", nullable = false)
    private LocalDate admissionDate;

    @Column(name = "fee_status", nullable = false)
    private String feeStatus;

    public int getId() {
      return id;
    }

    public void setId(int id) {
      this.id = id;
    }

    public String getStudentName() {
      return studentName;
    }

    public void setStudentName(String studentName) {
      this.studentName = studentName;
    }

    public String getEmail() {
      return email;
    }

    public void setEmail(String email) {
      this.email = email;
    }

    public String getPhoneNumber() {
      return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
      this.phoneNumber = phoneNumber;
    }

    public String getDepartment() {
      return department;
    }

    public void setDepartment(String department) {
      this.department = department;
    }

    public int getYear() {
      return year;
    }

    public void setYear(int year) {
      this.year = year;
    }

    public LocalDate getAdmissionDate() {
      return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
      this.admissionDate = admissionDate;
    }

    public String getFeeStatus() {
      return feeStatus;
    }

    public void setFeeStatus(String feeStatus) {
      this.feeStatus = feeStatus;
    }

  
  
}

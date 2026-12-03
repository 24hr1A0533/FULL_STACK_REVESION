package com.example.pen.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name="Patients")
public class HospitalEntity {



  @Id 
  @GeneratedValue
  private Integer id ; 
  @Column (nullable = false)
  private String patient_name;
  @Column(nullable = false)
   private Integer age;
   private String gender;
   private String mobile_number;
   private String disease;
   private String doctor_name;
   private Date admission_date;
   private String room_number;
   private String patient_status;

   public HospitalEntity(){

   }
   public HospitalEntity(Integer id, String patient_name, Integer age, String gender, String mobile_number,
      String disease, String doctor_name, Date admission_date, String room_number, String patient_status) {
    this.id = id;
    this.patient_name = patient_name;
    this.age = age;
    this.gender = gender;
    this.mobile_number = mobile_number;
    this.disease = disease;
    this.doctor_name = doctor_name;
    this.admission_date = admission_date;
    this.room_number = room_number;
    this.patient_status = patient_status;
   }
   public Integer getId() {
     return id;
   }
   public void setId(Integer id) {
     this.id = id;
   }
   public String getPatient_name() {
     return patient_name;
   }
   public void setPatient_name(String patient_name) {
     this.patient_name = patient_name;
   }
   public Integer getAge() {
     return age;
   }
   public void setAge(Integer age) {
     this.age = age;
   }
   public String getGender() {
     return gender;
   }
   public void setGender(String gender) {
     this.gender = gender;
   }
   public String getMobile_number() {
     return mobile_number;
   }
   public void setMobile_number(String mobile_number) {
    this. mobile_number = mobile_number;
   }
   public String getDisease() {
     return disease;
   }
   public void setDisease(String disease) {
     this.disease = disease;
   }
   public String getDoctor_name() {
     return doctor_name;
   }
   public void setDoctor_name(String doctor_name) {
     this.doctor_name = doctor_name;
   }
   public Date getAdmission_date() {
     return admission_date;
   }
   public void setAdmission_date(Date admission_date) {
     this.admission_date = admission_date;
   }
   public String getRoom_number() {
     return room_number;
   }
   public void setRoom_number(String room_number) {
     this.room_number = room_number;
   }
   public String getPatient_status() {
     return patient_status;
   }
   public void setPatient_status(String patient_status) {
     this.patient_status = patient_status;
   }

   



  

  
}

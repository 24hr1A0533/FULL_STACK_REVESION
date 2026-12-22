package com.fittrack.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.LocalDate;
@Entity @Table(name="members")
public class Member {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name; @Email @Column(unique=true) private String email; @NotBlank private String phone;
 private String gender; private LocalDate dateOfBirth; private LocalDate joiningDate; private String address;
 private Double height; private Double weight; private String emergencyContact; private String status="ACTIVE";
 public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getName(){return name;} public void setName(String name){this.name=name;}
 public String getEmail(){return email;} public void setEmail(String email){this.email=email;} public String getPhone(){return phone;} public void setPhone(String phone){this.phone=phone;}
 public String getGender(){return gender;} public void setGender(String gender){this.gender=gender;} public LocalDate getDateOfBirth(){return dateOfBirth;} public void setDateOfBirth(LocalDate v){dateOfBirth=v;}
 public LocalDate getJoiningDate(){return joiningDate;} public void setJoiningDate(LocalDate v){joiningDate=v;} public String getAddress(){return address;} public void setAddress(String v){address=v;}
 public Double getHeight(){return height;} public void setHeight(Double v){height=v;} public Double getWeight(){return weight;} public void setWeight(Double v){weight=v;}
 public String getEmergencyContact(){return emergencyContact;} public void setEmergencyContact(String v){emergencyContact=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
}

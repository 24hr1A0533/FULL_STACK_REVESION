package com.fittrack.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.LocalDate;
@Entity @Table(name="trainers")
public class Trainer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name; @Email @Column(unique=true) private String email; @NotBlank private String phone;
 private String specialization; private Integer experience; private Double salary; private LocalDate joiningDate; private String availability; private String status="ACTIVE";
 public Long getId(){return id;} public void setId(Long v){id=v;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getSpecialization(){return specialization;} public void setSpecialization(String v){specialization=v;} public Integer getExperience(){return experience;} public void setExperience(Integer v){experience=v;}
 public Double getSalary(){return salary;} public void setSalary(Double v){salary=v;} public LocalDate getJoiningDate(){return joiningDate;} public void setJoiningDate(LocalDate v){joiningDate=v;}
 public String getAvailability(){return availability;} public void setAvailability(String v){availability=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
}

package com.fittrack.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="membership_plans")
public class MembershipPlan {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name; @Positive private Integer durationDays; @Positive private Double price; private String description; private Boolean active=true;
 public Long getId(){return id;} public void setId(Long v){id=v;} public String getName(){return name;} public void setName(String v){name=v;}
 public Integer getDurationDays(){return durationDays;} public void setDurationDays(Integer v){durationDays=v;} public Double getPrice(){return price;} public void setPrice(Double v){price=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;} public Boolean getActive(){return active;} public void setActive(Boolean v){active=v;}
}

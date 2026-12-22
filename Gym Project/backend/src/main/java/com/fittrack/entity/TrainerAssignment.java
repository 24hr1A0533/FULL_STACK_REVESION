package com.fittrack.entity;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="trainer_assignments")
public class TrainerAssignment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="member_id") private Member member;
 @ManyToOne(optional=false) @JoinColumn(name="trainer_id") private Trainer trainer;
 private LocalDate startDate; private LocalDate endDate; private String status="ACTIVE";
 public Long getId(){return id;} public void setId(Long v){id=v;} public Member getMember(){return member;} public void setMember(Member v){member=v;}
 public Trainer getTrainer(){return trainer;} public void setTrainer(Trainer v){trainer=v;} public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;}
 public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate v){endDate=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
}

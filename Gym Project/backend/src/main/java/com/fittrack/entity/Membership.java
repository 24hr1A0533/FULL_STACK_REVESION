package com.fittrack.entity;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="memberships")
public class Membership {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="member_id") private Member member;
 @ManyToOne(optional=false) @JoinColumn(name="plan_id") private MembershipPlan plan;
 private LocalDate startDate; private LocalDate expiryDate; private String status="ACTIVE";
 public Long getId(){return id;} public void setId(Long v){id=v;} public Member getMember(){return member;} public void setMember(Member v){member=v;}
 public MembershipPlan getPlan(){return plan;} public void setPlan(MembershipPlan v){plan=v;} public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;}
 public LocalDate getExpiryDate(){return expiryDate;} public void setExpiryDate(LocalDate v){expiryDate=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
}

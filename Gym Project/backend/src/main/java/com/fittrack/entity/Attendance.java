package com.fittrack.entity;
import jakarta.persistence.*; import java.time.*;
@Entity @Table(name="attendance")
public class Attendance {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="member_id") private Member member;
 private LocalDate date; private LocalTime checkIn; private LocalTime checkOut;
 public Long getId(){return id;} public void setId(Long v){id=v;} public Member getMember(){return member;} public void setMember(Member v){member=v;}
 public LocalDate getDate(){return date;} public void setDate(LocalDate v){date=v;} public LocalTime getCheckIn(){return checkIn;} public void setCheckIn(LocalTime v){checkIn=v;}
 public LocalTime getCheckOut(){return checkOut;} public void setCheckOut(LocalTime v){checkOut=v;}
}

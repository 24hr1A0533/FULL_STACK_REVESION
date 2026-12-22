package com.fittrack.entity;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="payments")
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="member_id") private Member member;
 @ManyToOne @JoinColumn(name="membership_id") private Membership membership;
 private Double amount; private Double remainingBalance; private LocalDate paymentDate; private String paymentMethod; private String transactionReference; private String paymentStatus="SUCCESS";
 public Long getId(){return id;} public void setId(Long v){id=v;} public Member getMember(){return member;} public void setMember(Member v){member=v;}
 public Membership getMembership(){return membership;} public void setMembership(Membership v){membership=v;} public Double getAmount(){return amount;} public void setAmount(Double v){amount=v;}
 public Double getRemainingBalance(){return remainingBalance;} public void setRemainingBalance(Double v){remainingBalance=v;} public LocalDate getPaymentDate(){return paymentDate;} public void setPaymentDate(LocalDate v){paymentDate=v;}
 public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String v){paymentMethod=v;} public String getTransactionReference(){return transactionReference;} public void setTransactionReference(String v){transactionReference=v;}
 public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;}
}

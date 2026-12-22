package com.fittrack.service;
import com.fittrack.entity.*; import com.fittrack.exception.ResourceNotFoundException; import com.fittrack.repository.*; import org.springframework.stereotype.Service; import java.time.LocalDate; import java.util.List;
@Service public class PaymentService {
 private final PaymentRepository pr; private final MemberRepository mr; private final MembershipRepository ms;
 public PaymentService(PaymentRepository pr,MemberRepository mr,MembershipRepository ms){this.pr=pr;this.mr=mr;this.ms=ms;}
 public Payment create(Payment p){Member m=mr.findById(p.getMember().getId()).orElseThrow(()->new ResourceNotFoundException("Member not found"));p.setMember(m);if(p.getMembership()!=null&&p.getMembership().getId()!=null)p.setMembership(ms.findById(p.getMembership().getId()).orElse(null));if(p.getPaymentDate()==null)p.setPaymentDate(LocalDate.now());if(p.getPaymentStatus()==null)p.setPaymentStatus("SUCCESS");if(p.getRemainingBalance()==null)p.setRemainingBalance(0.0);return pr.save(p);}
 public List<Payment> findAll(){return pr.findAll();} public List<Payment> findByMember(Long id){return pr.findByMemberId(id);}
}

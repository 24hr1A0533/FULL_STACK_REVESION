package com.fittrack.service;
import com.fittrack.entity.*; import com.fittrack.exception.*; import com.fittrack.repository.*; import org.springframework.stereotype.Service; import java.time.LocalDate; import java.util.List;
@Service public class MembershipService {
 private final MembershipRepository mr; private final MembershipPlanRepository pr; private final MemberRepository mer;
 public MembershipService(MembershipRepository mr,MembershipPlanRepository pr,MemberRepository mer){this.mr=mr;this.pr=pr;this.mer=mer;}
 public MembershipPlan createPlan(MembershipPlan p){return pr.save(p);} public List<MembershipPlan> findPlans(){return pr.findAll();}
 public MembershipPlan updatePlan(Long id,MembershipPlan i){MembershipPlan p=pr.findById(id).orElseThrow(()->new ResourceNotFoundException("Plan not found"));p.setName(i.getName());p.setDurationDays(i.getDurationDays());p.setPrice(i.getPrice());p.setDescription(i.getDescription());p.setActive(i.getActive());return pr.save(p);}
 public void deletePlan(Long id){pr.deleteById(id);}
 public Membership createMembership(Membership request){Member m=mer.findById(request.getMember().getId()).orElseThrow(()->new ResourceNotFoundException("Member not found"));MembershipPlan p=pr.findById(request.getPlan().getId()).orElseThrow(()->new ResourceNotFoundException("Plan not found"));LocalDate start=request.getStartDate()==null?LocalDate.now():request.getStartDate();Membership x=new Membership();x.setMember(m);x.setPlan(p);x.setStartDate(start);x.setExpiryDate(start.plusDays(p.getDurationDays()));x.setStatus("ACTIVE");return mr.save(x);}
 public List<Membership> findAll(){return mr.findAll();} public void expirePastDue(){LocalDate today=LocalDate.now();for(Membership m:mr.findAll())if(m.getExpiryDate()!=null&&m.getExpiryDate().isBefore(today)&&!"EXPIRED".equals(m.getStatus())){m.setStatus("EXPIRED");mr.save(m);}}
}

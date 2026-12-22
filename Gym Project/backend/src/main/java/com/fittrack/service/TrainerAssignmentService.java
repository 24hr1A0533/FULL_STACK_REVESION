package com.fittrack.service;
import com.fittrack.entity.*; import com.fittrack.exception.*; import com.fittrack.repository.*; import org.springframework.stereotype.Service; import java.time.LocalDate; import java.util.List;
@Service public class TrainerAssignmentService {
 private final TrainerAssignmentRepository ar; private final MemberRepository mr; private final TrainerRepository tr;
 public TrainerAssignmentService(TrainerAssignmentRepository ar,MemberRepository mr,TrainerRepository tr){this.ar=ar;this.mr=mr;this.tr=tr;}
 public TrainerAssignment assign(TrainerAssignment a){Member m=mr.findById(a.getMember().getId()).orElseThrow(()->new ResourceNotFoundException("Member not found"));Trainer t=tr.findById(a.getTrainer().getId()).orElseThrow(()->new ResourceNotFoundException("Trainer not found"));if(!"ACTIVE".equals(t.getStatus()))throw new BusinessException("Only active trainers can be assigned");for(TrainerAssignment old:ar.findByMemberIdAndStatus(m.getId(),"ACTIVE")){old.setStatus("ENDED");old.setEndDate(LocalDate.now());ar.save(old);}a.setMember(m);a.setTrainer(t);a.setStartDate(a.getStartDate()==null?LocalDate.now():a.getStartDate());a.setStatus("ACTIVE");return ar.save(a);}
 public List<TrainerAssignment> findAll(){return ar.findAll();} public List<TrainerAssignment> findByTrainer(Long id){return ar.findByTrainerIdAndStatus(id,"ACTIVE");}
}

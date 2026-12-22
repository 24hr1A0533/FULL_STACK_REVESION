package com.fittrack.service;
import com.fittrack.entity.*; import com.fittrack.exception.ResourceNotFoundException; import com.fittrack.repository.*; import org.springframework.stereotype.Service; import java.time.LocalDate; import java.util.List;
@Service public class WorkoutService {
 private final WorkoutPlanRepository wr; private final MemberRepository mr; private final TrainerRepository tr;
 public WorkoutService(WorkoutPlanRepository wr,MemberRepository mr,TrainerRepository tr){this.wr=wr;this.mr=mr;this.tr=tr;}
 public WorkoutPlan create(WorkoutPlan w){Member m=mr.findById(w.getMember().getId()).orElseThrow(()->new ResourceNotFoundException("Member not found"));Trainer t=tr.findById(w.getTrainer().getId()).orElseThrow(()->new ResourceNotFoundException("Trainer not found"));w.setMember(m);w.setTrainer(t);if(w.getWorkoutDate()==null)w.setWorkoutDate(LocalDate.now());return wr.save(w);}
 public List<WorkoutPlan> findAll(){return wr.findAll();} public List<WorkoutPlan> findByMember(Long id){return wr.findByMemberId(id);}
}

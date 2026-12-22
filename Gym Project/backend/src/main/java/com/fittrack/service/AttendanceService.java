package com.fittrack.service;
import com.fittrack.entity.*; import com.fittrack.exception.*; import com.fittrack.repository.*; import org.springframework.stereotype.Service; import java.time.*; import java.util.List;
@Service public class AttendanceService {
 private final AttendanceRepository ar; private final MemberRepository mr; private final MembershipRepository ms;
 public AttendanceService(AttendanceRepository ar,MemberRepository mr,MembershipRepository ms){this.ar=ar;this.mr=mr;this.ms=ms;}
 public Attendance checkIn(Long memberId){Member m=mr.findById(memberId).orElseThrow(()->new ResourceNotFoundException("Member not found"));if(!"ACTIVE".equals(m.getStatus()))throw new BusinessException("Member is inactive");LocalDate today=LocalDate.now();boolean valid=ms.findByMemberId(memberId).stream().anyMatch(x->"ACTIVE".equals(x.getStatus())&&x.getExpiryDate()!=null&&!x.getExpiryDate().isBefore(today));if(!valid)throw new BusinessException("Member does not have a valid active membership");if(ar.findByMemberIdAndDateAndCheckOutIsNull(memberId,today).isPresent())throw new BusinessException("Member is already checked in");Attendance x=new Attendance();x.setMember(m);x.setDate(today);x.setCheckIn(LocalTime.now());return ar.save(x);}
 public Attendance checkOut(Long id){Attendance x=ar.findById(id).orElseThrow(()->new ResourceNotFoundException("Attendance not found"));if(x.getCheckOut()!=null)throw new BusinessException("Member is already checked out");LocalTime now=LocalTime.now();if(now.isBefore(x.getCheckIn()))throw new BusinessException("Check-out cannot be earlier than check-in");x.setCheckOut(now);return ar.save(x);}
 public List<Attendance> findAll(){return ar.findAll();} public List<Attendance> findByMember(Long id){return ar.findByMemberId(id);}
}

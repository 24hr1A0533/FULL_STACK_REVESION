package com.fittrack.service;
import com.fittrack.entity.Member; import com.fittrack.exception.*; import com.fittrack.repository.MemberRepository; import org.springframework.stereotype.Service;
import java.time.LocalDate; import java.util.List;
@Service public class MemberService {
 private final MemberRepository repository; public MemberService(MemberRepository r){repository=r;}
 public Member create(Member m){if(repository.findByEmail(m.getEmail()).isPresent())throw new BusinessException("Email already exists");if(m.getJoiningDate()==null)m.setJoiningDate(LocalDate.now());if(m.getStatus()==null)m.setStatus("ACTIVE");return repository.save(m);}
 public List<Member> findAll(){return repository.findAll();}
 public Member findById(Long id){return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Member not found")); }
 public Member update(Long id,Member i){Member m=findById(id);m.setName(i.getName());m.setEmail(i.getEmail());m.setPhone(i.getPhone());m.setGender(i.getGender());m.setDateOfBirth(i.getDateOfBirth());m.setAddress(i.getAddress());m.setHeight(i.getHeight());m.setWeight(i.getWeight());m.setEmergencyContact(i.getEmergencyContact());if(i.getStatus()!=null)m.setStatus(i.getStatus());return repository.save(m);}
 public void deactivate(Long id){Member m=findById(id);m.setStatus("INACTIVE");repository.save(m);}
}

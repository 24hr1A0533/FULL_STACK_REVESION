package com.fittrack.service;
import com.fittrack.entity.Trainer; import com.fittrack.exception.ResourceNotFoundException; import com.fittrack.repository.TrainerRepository; import org.springframework.stereotype.Service; import java.util.List;
@Service public class TrainerService {
 private final TrainerRepository r; public TrainerService(TrainerRepository r){this.r=r;}
 public Trainer create(Trainer t){if(t.getStatus()==null)t.setStatus("ACTIVE");return r.save(t);} public List<Trainer> findAll(){return r.findAll();}
 public Trainer findById(Long id){return r.findById(id).orElseThrow(()->new ResourceNotFoundException("Trainer not found")); }
 public Trainer update(Long id,Trainer i){Trainer t=findById(id);t.setName(i.getName());t.setEmail(i.getEmail());t.setPhone(i.getPhone());t.setSpecialization(i.getSpecialization());t.setExperience(i.getExperience());t.setSalary(i.getSalary());t.setAvailability(i.getAvailability());if(i.getStatus()!=null)t.setStatus(i.getStatus());return r.save(t);}
 public void deactivate(Long id){Trainer t=findById(id);t.setStatus("INACTIVE");r.save(t);}
}

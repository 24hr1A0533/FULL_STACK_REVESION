package com.example.pen.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.pen.Repository.HospitalRepository;
import com.example.pen.model.HospitalEntity;


@Component 
public class HospitalDao {

  private HospitalRepository repository;
  public HospitalDao(HospitalRepository repository) {
    this.repository = repository;
  }

  public HospitalEntity addPatients(HospitalEntity hospital){
    return repository.save(hospital);
  }

  public List<HospitalEntity> getAllPatients(){
    return repository.findAll();
  }
  
  
}

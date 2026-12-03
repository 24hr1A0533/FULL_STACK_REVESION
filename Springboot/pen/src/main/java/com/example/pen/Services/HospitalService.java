package com.example.pen.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.pen.DAO.HospitalDao;
import com.example.pen.model.HospitalEntity;
@Service 
public class HospitalService {
  private HospitalDao dao;

  public HospitalService(HospitalDao dao) {
    this.dao = dao;
  }
  
  public HospitalEntity addPatient(HospitalEntity hospital){
    return dao.addPatients(hospital);
  }
  
  public List<HospitalEntity> getAllPatients(){
    return  dao.getAllPatients();
    
  }
}

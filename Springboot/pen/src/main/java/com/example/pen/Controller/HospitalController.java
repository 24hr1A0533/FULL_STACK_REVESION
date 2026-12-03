package com.example.pen.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pen.Services.HospitalService;
import com.example.pen.model.HospitalEntity;

@RestController 
@RequestMapping ("/hospital")
@CrossOrigin (origins ="*")
public class HospitalController {

  private HospitalService service;
  

  public HospitalController(HospitalService service) {
    this.service = service;
  }
  @PostMapping ("/add")
  public HospitalEntity display(@RequestBody HospitalEntity hospital){
    return service.addPatient(hospital);
  }
  @GetMapping ("/patientslist")
  public List<HospitalEntity> getAllPatients(){
    return service.getAllPatients();
    
  }
  
}

package com.example.vehical.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.vehical.Model.VehicalEntity;
import com.example.vehical.Repository.VehicalRepository;
@Component 
public class VehicalDao {
  
    private VehicalRepository repository;

  public VehicalDao(VehicalRepository repository) {
    this.repository = repository;
  }

  public VehicalEntity addDetails(VehicalEntity room){
    return repository.save(room);
  }

  public List<VehicalEntity> displayAll(){
    return repository.findAll();
  }

  public VehicalEntity update(Integer id,VehicalEntity room){
    room.getVehicleId();
    return repository.save(room);
  }
  
  public void delete(Integer id){
    repository.deleteById(id);
  }
}

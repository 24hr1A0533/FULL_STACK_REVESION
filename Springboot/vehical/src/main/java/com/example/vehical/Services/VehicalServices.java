package com.example.vehical.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.vehical.DAO.VehicalDao;
import com.example.vehical.Model.VehicalEntity;
@Service 
public class VehicalServices {
  private VehicalDao dao;
  public VehicalServices(VehicalDao dao) {
    this.dao = dao;
  }
    public VehicalEntity addDetails(VehicalEntity room){
    return dao.addDetails(room);
  }

   public List<VehicalEntity> displayAll(){
    return dao.displayAll();
  }

  public VehicalEntity update(Integer id, VehicalEntity room){
    return dao.update(id, room);
  }

  public void delete(Integer id){
    dao.delete(id);
  }

  
  
  
}

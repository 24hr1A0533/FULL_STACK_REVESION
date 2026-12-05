package com.example.museum.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.museum.DAO.MusumDao;
import com.example.museum.Model.MuseumEntity;
@Service 
public class MusiumServices {
  private MusumDao dao;

  public MusiumServices(MusumDao dao) {
    this.dao = dao;
  }

    public MuseumEntity addDetails(MuseumEntity room){
    return dao.addDetails(room);
  }

   public List<MuseumEntity> displayAll(){
    return dao.displayAll();
  }

  public MuseumEntity update(Integer id, MuseumEntity room){
    return dao.update(id, room);
  }

  public void delete(Integer id){
    dao.delete(id);
  }
  

  
}

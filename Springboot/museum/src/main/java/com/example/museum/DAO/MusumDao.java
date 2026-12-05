package com.example.museum.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.museum.Model.MuseumEntity;
import com.example.museum.Repository.MuseumRepository;
@Component 
public class MusumDao {
  private MuseumRepository repositor;

  public MusumDao(MuseumRepository repositor) {
    this.repositor = repositor;
  }

   public MuseumEntity addDetails(MuseumEntity room){
    return repositor.save(room);
  }

  public List<MuseumEntity> displayAll(){
    return repositor.findAll();
  }

  public MuseumEntity update(Integer id,MuseumEntity room){
    room.getArtifactId();
    return repositor.save(room);
  }
  
  public void delete(Integer id){
    repositor.deleteById(id);
  }
  
  
}

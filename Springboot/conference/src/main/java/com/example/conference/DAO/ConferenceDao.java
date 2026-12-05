package com.example.conference.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.conference.Model.ConferenceEntity;
import com.example.conference.Repository.ConferenceRepository;

@Component 
public class ConferenceDao {

  private ConferenceRepository repository;

  public ConferenceDao(ConferenceRepository repository) {
    this.repository = repository;
  }

  public ConferenceEntity addDetails(ConferenceEntity room){
    return repository.save(room);
  }

  public List<ConferenceEntity> displayAll(){
    return repository.findAll();
  }

  public ConferenceEntity update(Integer id,ConferenceEntity room){
    room.setRoomId(id);
    return repository.save(room);
  }
  
  public void delete(Integer id){
    repository.deleteById(id);
  }
  
  
}

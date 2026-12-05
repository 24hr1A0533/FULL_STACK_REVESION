package com.example.conference.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.conference.DAO.ConferenceDao;
import com.example.conference.Model.ConferenceEntity;

@Service 
public class ConferenceServices {
  private ConferenceDao dao;

  public ConferenceServices(ConferenceDao dao) {
    this.dao = dao;
  }

    public ConferenceEntity addDetails(ConferenceEntity room){
    return dao.addDetails(room);
  }

   public List<ConferenceEntity> displayAll(){
    return dao.displayAll();
  }

  public ConferenceEntity update(Integer id, ConferenceEntity room){
    return dao.update(id, room);
  }

  public void delete(Integer id){
    dao.delete(id);
  }
  
  
}

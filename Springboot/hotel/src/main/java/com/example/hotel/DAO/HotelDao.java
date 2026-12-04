package com.example.hotel.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.hotel.Model.HotelEntity;
import com.example.hotel.Repository.HotelRepository;

@Component 
public class HotelDao {
  private HotelRepository repository;

  public HotelDao(HotelRepository repository) {
    this.repository = repository;
  }

  public HotelEntity addEntry(HotelEntity hotel){
    return repository.save(hotel);
  }

  public List<HotelEntity> displayAll(){
    return repository.findAll();
  }

  public HotelEntity getByIdHotelDetails(Integer id){
    return repository.getById(id);
  }

  public HotelEntity updateDetails(Integer id , HotelEntity hotel){
    hotel.setId(id);
    return repository.save(hotel);
  }

  public void  deleteOrder(Integer id){
     repository.deleteById(id);
  }



  public List<HotelEntity> displayByName(String name){
    return repository.getByCustomerName(name);
  }


  
  
}

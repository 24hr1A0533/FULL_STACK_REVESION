package com.example.hotel.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.hotel.DAO.HotelDao;
import com.example.hotel.Model.HotelEntity;
@Service 
public class HotelService {
  private HotelDao dao;

  public HotelService(HotelDao dao) {
    this.dao = dao;
  }
  
  public HotelEntity addEntry(HotelEntity hotel){
    return dao.addEntry(hotel);
  }

   public List<HotelEntity> displayAll(){
    return dao.displayAll();
  }

  public HotelEntity getByIdHotelDetails(Integer id){
    return dao.getByIdHotelDetails(id);
  }
  
  public HotelEntity updateDestails(Integer id,HotelEntity hotel){
    return dao.updateDetails(id, hotel );
  }

   public void  deleteOrder(Integer id){
     dao.deleteOrder(id);
  }

   public List<HotelEntity> displayByName(String name){
    return dao.displayByName(name);
  }

  
}

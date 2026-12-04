package com.example.hotel.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel.Model.HotelEntity;
import com.example.hotel.Service.HotelService;

@RestController 
@RequestMapping ("/api")
@CrossOrigin(
    origins = {"http://127.0.0.1:5500", "http://localhost:5500"},
    allowedHeaders = "Content-Type",
    methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE},
    maxAge = 3600
)
public class Controller {

  private HotelService service;

  public Controller(HotelService service) {
    this.service = service;
  }

  @PostMapping ("/orders")
    public HotelEntity addEntry(@RequestBody HotelEntity hotel){
    return service.addEntry(hotel);
  }
  @GetMapping ("/allOrders")
  public List<HotelEntity> displayAll(){
    return service.displayAll();
  }
  @GetMapping("/id/{id}")
  public HotelEntity getByIdHotelDetails(@PathVariable Integer id){
    return service.getByIdHotelDetails(id);
  }

  @PutMapping ("/update/{id}")
  public HotelEntity updateDetails(@PathVariable Integer id,@RequestBody HotelEntity hotel){
    return service.updateDestails(id, hotel);
  }

  @DeleteMapping ("/delete/{id}")
   public String  deleteOrder(@PathVariable Integer id){
     try{
      service.deleteOrder(id);
      return "deleted successfully";
     }catch(Exception e){
      return "something went wrong";
     }

  }

  @GetMapping("/name")
  public List<HotelEntity> displayByName(@RequestParam("name") String name){
    return service.displayByName(name);
    
  }






  
  
  
  

  


  


  

  
}

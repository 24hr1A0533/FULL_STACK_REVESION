package com.example.vehical.Controller;


import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vehical.Model.VehicalEntity;
import com.example.vehical.Services.VehicalServices;
@CrossOrigin (origins = "*")
@RestController 
@RequestMapping ("/api")

public class VehicalController {
  private VehicalServices services;

  public VehicalController(VehicalServices services) {
    this.services = services;
  }

  @PostMapping ("/conference")
  public  VehicalEntity addDetails(@RequestBody   VehicalEntity room){
    return services.addDetails(room);
  }

  @GetMapping ("/all")
  public List< VehicalEntity> displayAll(){
    return services.displayAll();
  }

  @PutMapping ("/update/{id}")
  public  VehicalEntity update(@PathVariable  Integer id,@RequestBody  VehicalEntity room){
    return services.update(id, room);

  }

  @DeleteMapping ("/delete/{id}")
  public String delete(@PathVariable Integer id){
    try{
        services.delete(id);
        return "deleted successfully";
    }catch(Exception e){
      return  "something went wrong";
    }
    

  }

  


  

  
  
}

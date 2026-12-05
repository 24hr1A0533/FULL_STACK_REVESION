package com.example.museum.Controller;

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

import com.example.museum.Model.MuseumEntity;
import com.example.museum.Services.MusiumServices;
@CrossOrigin (origins = "*")
@RestController 
@RequestMapping ("/api")
public class MusiumController {

  private MusiumServices services;

  public MusiumController(MusiumServices services) {
    this.services = services;
  }
   @PostMapping ("/conference")
  public  MuseumEntity addDetails(@RequestBody   MuseumEntity room){
    return services.addDetails(room);
  }

  @GetMapping ("/all")
  public List< MuseumEntity> displayAll(){
    return services.displayAll();
  }

  @PutMapping ("/update/{id}")
  public  MuseumEntity update(@PathVariable  Integer id,@RequestBody  MuseumEntity room){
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

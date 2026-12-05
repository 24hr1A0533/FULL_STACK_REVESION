package com.example.conference.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.conference.Model.ConferenceEntity;
import com.example.conference.Service.ConferenceServices;

@RestController 
@RequestMapping ("/api")
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
public class ConferenceController {
  private ConferenceServices service;

  public ConferenceController(ConferenceServices service) {
    this.service = service;
  }

  @PostMapping ("/conference")
  public  ConferenceEntity addDetails(@RequestBody  ConferenceEntity room){
    return service.addDetails(room);
  }

  @GetMapping ("/all")
  public List<ConferenceEntity> displayAll(){
    return service.displayAll();
  }

  @PutMapping ("/update/{id}")
  public ConferenceEntity update(@PathVariable  Integer id,@RequestBody ConferenceEntity room){
    return service.update(id, room);

  }

  @DeleteMapping ("/delete/{id}")
  public String delete(@PathVariable Integer id){
    try{
        service.delete(id);
        return "deleted successfully";
    }catch(Exception e){
      return  "something went wrong";
    }
    

  }
  
  
}

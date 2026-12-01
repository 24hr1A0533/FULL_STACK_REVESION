package com.example.demo12.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ammu") 
public class StudentController {
  
  @GetMapping("/lohith") 
  public  String method(){
    return "annaaa";
  }
  
  @GetMapping("/anna")
  public String display(){
    return "learyear";
  } 
  
}

package com.example.task4.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class StudentController {

  @GetMapping("/samosa/{id}") 
  public String display(@PathVariable  String id ){
    return "student id :"+id;
  }

  
  
}


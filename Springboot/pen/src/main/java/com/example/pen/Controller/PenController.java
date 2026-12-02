package com.example.pen.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.pen.Services.StudentServices;
import com.example.pen.model.Pen;

@RestController

public class PenController {

  private  final StudentServices service;
    PenController(StudentServices service){
      this.service=service;
  }

  @GetMapping
  public String display() {
    return "kishore";

  }

  @PostMapping 
  public Pen addStudent(@RequestBody Pen pen){
     return service.addStudent(pen);
  }
  

}

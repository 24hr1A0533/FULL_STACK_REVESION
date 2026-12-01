package com.example.task3.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/student")
public class StudentController {
  @GetMapping("/map")
  public String display(){
    return "kishore 102 cse ";
  }

  @GetMapping("/name")
  public String display1(){
    return "c s kishore royal";
  }

  @GetMapping ("/department")
  public String display2(){
    return "cse";
  }


  
}

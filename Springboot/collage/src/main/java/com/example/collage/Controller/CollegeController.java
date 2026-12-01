package com.example.collage.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/animal")

public class CollegeController {

  @GetMapping("/college") 
  public String  display(){
    return  "mother tersesa institute of engineering and technology";
  }
  
  @GetMapping("/department") 
  public String  display1(){
    return  "computer sicience and engineering";
  }

  
  @GetMapping("/course") 
  public String  display2(){
    return  "java , python ,spring boot";
  }


  
}

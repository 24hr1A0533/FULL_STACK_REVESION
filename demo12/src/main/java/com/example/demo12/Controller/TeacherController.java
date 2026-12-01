package com.example.demo12.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Teacher") 

public class TeacherController {
  @GetMapping ("/lohith")
  public String name(){
    return "kishore";
  }

  @PostMapping("/leapyear/{year}")
  public int displays(@PathVariable int year){
    return year;
  }

    @DeleteMapping("/leapyear1/{year}")
  public int displays1(@PathVariable int year){
    return year;
  }




  
}

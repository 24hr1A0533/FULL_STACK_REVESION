package com.example.kishu.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class WelcomeController {

  @GetMapping ("/welcome")
  public String display(){
    return "Welcome to Spring Boot Development";
  }

  @GetMapping("/about")
  public String display1(){
    return "i am kishore i am also a java full stack developer";
  }

  
  
}

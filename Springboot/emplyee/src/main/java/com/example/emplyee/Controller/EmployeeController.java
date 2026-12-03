package com.example.emplyee.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.emplyee.Services.EmployeeServices;
@RestController 
public class EmployeeController {
  private EmployeeServices services;

  public EmployeeController(EmployeeServices services) {
    this.services = services;
  }
  
  
}

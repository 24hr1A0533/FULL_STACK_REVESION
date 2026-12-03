package com.example.emplyee.Services;

import org.springframework.stereotype.Service;

import com.example.emplyee.Dao.EmployeeDAO;
@Service 
public class EmployeeServices {
  private EmployeeDAO dao;

  public EmployeeServices(EmployeeDAO dao) {
    this.dao = dao;
  }
  

  
}

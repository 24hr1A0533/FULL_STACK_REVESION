package com.example.emplyee.Dao;

import org.springframework.stereotype.Component;

import com.example.emplyee.Repository.EmployeRepository;
@Component 
public class EmployeeDAO {
  private EmployeRepository repository;

  public EmployeeDAO(EmployeRepository repository) {
    this.repository = repository;
  }
  
  
}

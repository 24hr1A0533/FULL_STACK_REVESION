package com.example.pen.Services;

import org.springframework.stereotype.Service;

import com.example.pen.DAO.StudentDAO;
import com.example.pen.model.Pen;

@Service 
public class StudentServices {
  private final StudentDAO dao;
  
  public StudentServices(StudentDAO dao){
    this.dao=dao;
  }


  public Pen addStudent(Pen pen){
    return dao.saveStudent(pen);
  }
  
}

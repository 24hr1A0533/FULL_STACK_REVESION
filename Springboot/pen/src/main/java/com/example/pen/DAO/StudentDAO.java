package com.example.pen.DAO;

import org.springframework.stereotype.Component;

import com.example.pen.Repository.StudentRepository;
import com.example.pen.model.Pen;

@Component
public class StudentDAO {
  private StudentRepository repository;

  StudentDAO(StudentRepository repository){
    this.repository=repository;
  }
  public Pen saveStudent(Pen pen){
      return repository.save(pen);
  }


}

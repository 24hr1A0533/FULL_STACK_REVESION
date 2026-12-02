package com.example.project.Services;

import com.example.project.DAO.StudentDAO;
import com.example.project.Model.StudentEntity;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentServices {
  private StudentDAO DAO;
  StudentServices(StudentDAO DAO){
    this.DAO=DAO;
  }

  public StudentEntity addstu(StudentEntity student){
    return DAO.addStudent(student);
  }

  public List<StudentEntity> stuDisplay(){
    return DAO.getAllStudents();
  }

  public void deletestudents(int id){
     DAO.readbyId(id);
  }

  public StudentEntity updateStudentss(int id ,StudentEntity students){
    return DAO.updatestudents(id, students);

  }


 

}

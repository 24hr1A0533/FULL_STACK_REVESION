package com.example.project.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.project.Model.StudentEntity;
import com.example.project.Repository.StudentRepository;

@Component 
public class StudentDAO {
  private StudentRepository repository;

  StudentDAO(StudentRepository repository){
    this.repository=repository;
  }

  public StudentEntity addStudent(StudentEntity student){
    return repository.save(student);
  }

  public List<StudentEntity> getAllStudents(){
    return repository.findAll();
    
  }

  public void readbyId(int id){
     repository.deleteById(id);
  }

   public StudentEntity updatestudents(int id, StudentEntity students){
    StudentEntity olddata=repository.findById(id).orElseThrow();
    olddata.setStudentName(students.getStudentName());
    olddata.setId(students.getId());
    olddata.setAdmissionDate(students.getAdmissionDate());
    olddata.setDepartment(students.getDepartment());
    olddata.setYear(students.getYear());
    olddata.setEmail(students.getEmail());
    olddata.setFeeStatus(students.getFeeStatus());
    return repository.save(olddata);
  }
  
}

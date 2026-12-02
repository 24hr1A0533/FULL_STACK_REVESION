package com.example.project.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.Model.StudentEntity;
import com.example.project.Services.StudentServices;

@RestController 
@RequestMapping("/api")
public class StudentController {

  private StudentServices services;
  StudentController(StudentServices services){
    this.services=services;
  }
  @PostMapping("/students")
  public StudentEntity adds(@RequestBody StudentEntity student){
    return services.addstu(student);
  }

  @GetMapping("/student")
  public List<StudentEntity> show(){
    return services.stuDisplay();
  }

  @PutMapping("/student/{id}")
  public void Del(@PathVariable int id){
    try{
      services.deletestudents(id);
      System.out.println("deleted successfully");
    }catch(Exception e ){
      System.out.println("error ");
    }
  }

  @PutMapping ("/update/{id}")
  public StudentEntity updating(@PathVariable int id,@RequestBody StudentEntity students){
    return services.updateStudentss(id, students);
  }


}

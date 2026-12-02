package com.example.pen.Services;

import java.util.List;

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
  

  public List<Pen> getallstu(){
    return dao.getallStudents();
  }

  public Pen getstuid(int id ){
    return dao.readById(id);
  }

  public void getdele(int ids){
     dao.deleteStudent(ids);
  }

  public Pen updata(int id ,Pen pen){
    return  dao.updateStudent(id, pen);
  }

}

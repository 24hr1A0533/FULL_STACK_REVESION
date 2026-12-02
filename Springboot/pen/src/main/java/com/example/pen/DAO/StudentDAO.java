package com.example.pen.DAO;

import java.util.List;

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

  public List<Pen> getallStudents(){
    return repository.findAll();
  }


  public Pen readById(int id){
    return repository.findById(id).get();
  }

    public void deleteStudent(int ids) {
        repository.deleteById(ids);
    }

    public Pen updateStudent(int id, Pen pen){
      Pen olddata=repository.findById(id).orElseThrow();
      olddata.setName(pen.getName());
      olddata.setDep(pen.getDep());
      olddata.setAge(pen.getAge());
      return repository.save(olddata);
    }



}

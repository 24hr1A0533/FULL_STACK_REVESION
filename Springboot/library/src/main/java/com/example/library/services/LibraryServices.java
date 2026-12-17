package com.example.library.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.library.dao.Librarydao;
import com.example.library.model.LibraryEntity;

@Service
public class LibraryServices {
  private Librarydao dao;

  public LibraryServices(Librarydao dao) {
    this.dao = dao;
  }
  public LibraryEntity adddetails(LibraryEntity library){
    return dao.adddetails(library);
  }
  

  public List<LibraryEntity> getdetails(){
    return dao.alldetails();
  }
}

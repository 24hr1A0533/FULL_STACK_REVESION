package com.example.library.dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.library.model.LibraryEntity;
import com.example.library.repository.LibraryRepository;

@Component
public class Librarydao {
  private LibraryRepository  repository;

  public Librarydao(LibraryRepository repository) {
    this.repository = repository;
  }
  public LibraryEntity adddetails (LibraryEntity library){
    return repository.save(library);
  }
  
  public List<LibraryEntity> alldetails(){
    return repository.findAll();
  }
  
}

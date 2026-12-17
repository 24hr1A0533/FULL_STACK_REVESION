package com.example.library.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.library.model.LibraryEntity;
import com.example.library.services.LibraryServices;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class LibraryController {
  private LibraryServices services;

  public LibraryController(LibraryServices services) {
    this.services = services;
  }

  @PostMapping("/add")
  public LibraryEntity adddetails(@RequestBody LibraryEntity library)
  {
return services.adddetails(library);
  }
@GetMapping("/details")
  public List<LibraryEntity> getdetails(){
    return services.getdetails();
  }
  
}

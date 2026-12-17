package com.example.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library.model.LibraryEntity;



public interface LibraryRepository extends JpaRepository <LibraryEntity,Integer> {
  
}

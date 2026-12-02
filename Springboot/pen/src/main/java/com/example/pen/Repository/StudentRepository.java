package com.example.pen.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pen.model.Pen;

public interface StudentRepository extends JpaRepository <Pen,Integer> {
  
}

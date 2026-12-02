package com.example.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Integer> {
  
}

package com.example.pen.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pen.model.HospitalEntity;

public interface HospitalRepository extends JpaRepository<HospitalEntity,Integer>{
  
  
}

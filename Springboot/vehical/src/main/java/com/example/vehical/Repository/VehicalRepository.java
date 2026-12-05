package com.example.vehical.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.vehical.Model.VehicalEntity;

public interface  VehicalRepository extends JpaRepository<VehicalEntity,Integer> {
  
}

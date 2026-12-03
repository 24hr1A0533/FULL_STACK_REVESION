package com.example.emplyee.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.emplyee.Model.EmployeEntity;

public interface EmployeRepository extends JpaRepository<EmployeEntity,Integer> {
  
}

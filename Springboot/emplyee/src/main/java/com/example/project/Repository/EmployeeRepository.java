package com.example.project.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.Model.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {

    List<EmployeeEntity> findByDepartment(String department);

    List<EmployeeEntity> findByDesignation(String designation);

    List<EmployeeEntity> findBySalaryGreaterThan(Double amount);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Integer id);
}

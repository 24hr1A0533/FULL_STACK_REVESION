package com.example.project.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.project.Model.EmployeeEntity;
import com.example.project.Repository.EmployeeRepository;

@Component
public class EmployeeDAO {

    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeEntity addEmployee(EmployeeEntity employee) {
        return repository.save(employee);
    }

    public List<EmployeeEntity> getAllEmployees() {
        return repository.findAll();
    }

    public Optional<EmployeeEntity> findEmployeeById(Integer id) {
        return repository.findById(id);
    }

    public EmployeeEntity updateEmployee(EmployeeEntity employee) {
        return repository.save(employee);
    }

    public void deleteEmployee(Integer id) {
        repository.deleteById(id);
    }

    public List<EmployeeEntity> findByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    public List<EmployeeEntity> findByDesignation(String designation) {
        return repository.findByDesignation(designation);
    }

    public List<EmployeeEntity> findBySalaryAbove(Double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }

    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }

    public boolean emailExistsForAnotherEmployee(String email, Integer employeeId) {
        return repository.existsByEmailAndIdNot(email, employeeId);
    }
}

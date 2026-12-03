package com.example.project.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.Model.EmployeeEntity;
import com.example.project.Services.EmployeeServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeServices employeeServices;

    public EmployeeController(EmployeeServices employeeServices) {
        this.employeeServices = employeeServices;
    }

    @PostMapping
    public ResponseEntity<EmployeeEntity> addEmployee(@Valid @RequestBody EmployeeEntity employee) {
        EmployeeEntity savedEmployee = employeeServices.addEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeEntity>> getAllEmployees() {
        return ResponseEntity.ok(employeeServices.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeEntity> getEmployeeById(@PathVariable Integer id) {
        return ResponseEntity.ok(employeeServices.getEmployeeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeEntity> updateEmployee(
            @PathVariable Integer id,
            @Valid @RequestBody EmployeeEntity employee) {
        return ResponseEntity.ok(employeeServices.updateEmployee(id, employee));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Integer id) {
        employeeServices.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/department/{department}")
    public ResponseEntity<List<EmployeeEntity>> findByDepartment(@PathVariable String department) {
        return ResponseEntity.ok(employeeServices.findByDepartment(department));
    }

    @GetMapping("/designation/{designation}")
    public ResponseEntity<List<EmployeeEntity>> findByDesignation(@PathVariable String designation) {
        return ResponseEntity.ok(employeeServices.findByDesignation(designation));
    }

    @GetMapping("/salary/above/{amount}")
    public ResponseEntity<List<EmployeeEntity>> findBySalaryAbove(@PathVariable Double amount) {
        return ResponseEntity.ok(employeeServices.findBySalaryAbove(amount));
    }
}

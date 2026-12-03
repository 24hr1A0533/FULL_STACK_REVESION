package com.example.project.Services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.project.DAO.EmployeeDAO;
import com.example.project.Model.EmployeeEntity;

@Service
public class EmployeeServices {

    private final EmployeeDAO employeeDAO;

    public EmployeeServices(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    public EmployeeEntity addEmployee(EmployeeEntity employee) {
        validateSalary(employee.getSalary());
        if (employeeDAO.emailExists(employee.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An employee with this email already exists.");
        }
        return employeeDAO.addEmployee(employee);
    }

    public List<EmployeeEntity> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }

    public EmployeeEntity getEmployeeById(Integer id) {
        return employeeDAO.findEmployeeById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee with ID " + id + " was not found."));
    }

    public EmployeeEntity updateEmployee(Integer id, EmployeeEntity updatedEmployee) {
        EmployeeEntity existingEmployee = getEmployeeById(id);
        validateSalary(updatedEmployee.getSalary());
        if (employeeDAO.emailExistsForAnotherEmployee(updatedEmployee.getEmail(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An employee with this email already exists.");
        }

        updatedEmployee.setId(existingEmployee.getId());
        return employeeDAO.updateEmployee(updatedEmployee);
    }

    public void deleteEmployee(Integer id) {
        getEmployeeById(id);
        employeeDAO.deleteEmployee(id);
    }

    public List<EmployeeEntity> findByDepartment(String department) {
        return employeeDAO.findByDepartment(department);
    }

    public List<EmployeeEntity> findByDesignation(String designation) {
        return employeeDAO.findByDesignation(designation);
    }

    public List<EmployeeEntity> findBySalaryAbove(Double amount) {
        return employeeDAO.findBySalaryAbove(amount);
    }

    private void validateSalary(Double salary) {
        if (salary == null || salary <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Salary must be greater than zero.");
        }
    }
}

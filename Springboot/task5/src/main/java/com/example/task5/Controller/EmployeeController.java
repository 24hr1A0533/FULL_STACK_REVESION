package com.example.task5.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.task5.model.Employee;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

   @GetMapping
    public String getAllEmployees() {
        return "Displaying all employees";
    }

    @GetMapping("/{id}")
    public String getEmployeeById(@PathVariable int id) {
        return "Displaying employee with ID: " + id;
    }

    @PostMapping
    public String addEmployee(@RequestBody Employee employee) {
        return "Employee added successfully: "
                + employee.getEmployeeName();
    }

    @PutMapping("/{id}")
    public String updateSalary(@PathVariable int id,
                               @RequestBody Employee employee) {
        return "Salary updated for employee ID: " + id;
  
}
}

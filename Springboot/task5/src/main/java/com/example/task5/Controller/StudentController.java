package com.example.task5.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.task5.model.Student;

@RestController 
@RequestMapping("/kishuu")
public class StudentController {

  @GetMapping("/students")
  public String display(@RequestParam String name , String id){
    return "name:"+name+" "+id;
  }

  @GetMapping("/employee/{id}")
  public String display1(@PathVariable int id,
    @RequestParam String dep){
    return "employee ID:"+id+"\nDepartment:"+dep;
  }

  @GetMapping("/calculator")
  public String cal(@RequestParam int a,int b){
    return "sum:"+(a+b);
  }
  @GetMapping("/calculator1")
  public String call(@RequestParam int a,int b){
    return "mul:"+(a*b);
  }


  @GetMapping
  public String getAllStudents(){
    return "display all students";
  }
   @GetMapping("/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Displaying student with ID: " + id;
    }

    @PostMapping("/hlo")
    public String addStudent(@RequestBody Student student){
      return "student added successfully:"+student.getName();
    }

     @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id,
                                @RequestBody Student student) {
        return "Student with ID " + id + " updated successfully";
    }


    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student with ID " + id + " deleted successfully";
    }







  
}

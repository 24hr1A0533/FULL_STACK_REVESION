
package com.example.studentmanagement.Controller;

import java.util.ArrayList;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanagement.model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // ArrayList for temporary storage
    private ArrayList<Student> students = new ArrayList<>();

    // Constructor with sample student records
    public StudentController() {

        students.add(new Student(101, "Rahul", 21,
                "Male", "CSE", "rahul@gmail.com", 85.5));

        students.add(new Student(102, "Priya", 20,
                "Female", "ECE", "priya@gmail.com", 92.0));

        students.add(new Student(103, "Kishore", 21,
                "Male", "CSE", "kishore@gmail.com", 95.0));

        students.add(new Student(104, "Anjali", 22,
                "Female", "IT", "anjali@gmail.com", 78.5));
    }

    // 1. GET - Display all students
    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // 2. GET - Search student by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {

        for (Student student : students) {
            if (student.getStudentId() == id) {
                return ResponseEntity.ok(student);
            }
        }

        return ResponseEntity.status(404)
                .body("Student not found");
    }

    // 3. GET - Search students by department
    @GetMapping("/department")
    public ArrayList<Student> getStudentsByDepartment(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getDepartment().equalsIgnoreCase(name)) {
                result.add(student);
            }
        }

        return result;
    }

    // 4. GET - Search students by name
    @GetMapping("/search")
    public ArrayList<Student> searchStudents(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getStudentName()
                    .toLowerCase()
                    .contains(name.toLowerCase())) {

                result.add(student);
            }
        }

        return result;
    }

    // 5. GET - Filter students by minimum marks
    @GetMapping("/filter")
    public ArrayList<Student> filterStudents(
            @RequestParam double minMarks) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getMarks() > minMarks) {
                result.add(student);
            }
        }

        return result;
    }

    // 6. POST - Add a new student
    @PostMapping
    public ResponseEntity<String> addStudent(
            @RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return ResponseEntity.badRequest()
                        .body("Student ID already exists");
            }
        }

        students.add(student);

        return ResponseEntity.ok(
                "Student added successfully");
    }

    // 7. PUT - Update student details
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        for (Student student : students) {

            if (student.getStudentId() == id) {

                student.setStudentName(
                        updatedStudent.getStudentName());

                student.setAge(updatedStudent.getAge());

                student.setGender(
                        updatedStudent.getGender());

                student.setDepartment(
                        updatedStudent.getDepartment());

                student.setEmail(
                        updatedStudent.getEmail());

                student.setMarks(updatedStudent.getMarks());

                return ResponseEntity.ok(
                        "Student updated successfully");
            }
        }

        return ResponseEntity.status(404)
                .body("Student not found");
    }

    // 8. DELETE - Delete student by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable int id) {

        for (Student student : students) {

            if (student.getStudentId() == id) {

                students.remove(student);

                return ResponseEntity.ok(
                        "Student deleted successfully");
            }
        }

        return ResponseEntity.status(404)
                .body("Student not found");
    }

    // ADDITIONAL CHALLENGES

    // 9. Count total students
    @GetMapping("/count")
    public int countStudents() {
        return students.size();
    }

    // 10. Display students with marks above 90
    @GetMapping("/top-marks")
    public ArrayList<Student> getTopStudents() {

        ArrayList<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getMarks() > 90) {
                result.add(student);
            }
        }

        return result;
    }

    // 11. Search by department and gender
    @GetMapping("/filter-details")
    public ArrayList<Student> filterByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student student : students) {

            if (student.getDepartment()
                    .equalsIgnoreCase(department)
                    && student.getGender()
                    .equalsIgnoreCase(gender)) {

                result.add(student);
            }
        }

        return result;
    }

    // 12. Student with highest marks
    @GetMapping("/highest")
    public ResponseEntity<?> getHighestMarksStudent() {

        if (students.isEmpty()) {
            return ResponseEntity.status(404)
                    .body("No students available");
        }

        Student highest = students.get(0);

        for (Student student : students) {
            if (student.getMarks() > highest.getMarks()) {
                highest = student;
            }
        }

        return ResponseEntity.ok(highest);
    }

    // 13. Calculate average marks
    @GetMapping("/average")
    public double getAverageMarks() {

        if (students.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (Student student : students) {
            total += student.getMarks();
        }

        return total / students.size();
    }
}

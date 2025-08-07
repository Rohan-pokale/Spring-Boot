package com.rohan.project.Controller;


import com.rohan.project.Model.Student;
import com.rohan.project.Service.studentService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping(value = "/student",consumes ="application/json", produces = "application/json")
public class studentController {

    studentService studentService;

    @PostMapping
    public void addStudent(@RequestBody Student student) {
       studentService.addStudent(student);
    }
    @PutMapping
    public void updateStudent(Student student) {
        studentService.updateStudent(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable  int id) {
        Student student=studentService.getStudentById(id);
        return student;
    }
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}

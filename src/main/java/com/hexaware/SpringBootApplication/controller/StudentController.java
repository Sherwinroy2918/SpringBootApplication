package com.hexaware.SpringBootApplication.controller;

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

import com.hexaware.SpringBootApplication.entity.Student;
import com.hexaware.SpringBootApplication.service.DepartmentService;
import com.hexaware.SpringBootApplication.service.StudentService;

@RestController
@RequestMapping("api/student")
public class StudentController {

    private StudentService studentService;

    private DepartmentService departmentService;

    public StudentController(StudentService studentService, DepartmentService departmentService) {
        super();
        this.studentService = studentService;
        this.departmentService = departmentService;
    }

    // Communication between http request and response - client (POSTMAN app)
    @PostMapping
    public ResponseEntity<Student> createUser(@RequestBody Student stud) {
        Student savedStudent = studentService.createUser(stud);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Student>> getStudents(){
        List<Student> getStudent = studentService.getAllStudents();
        return new ResponseEntity<>(getStudent, HttpStatus.OK);
    }
    
    @GetMapping("{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable("id") int studId) {
        Student getStudentById = studentService.getStudentById(studId);
        if (getStudentById != null) {
            return new ResponseEntity<>(getStudentById, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable("id") int studId) {
        try {
            studentService.deleteStudentById(studId);
            return new ResponseEntity<>("Student with ID " + studId + " has been successfully deleted.", HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("{id}")
    public ResponseEntity<String> updateStudent(@PathVariable("id") int id, @RequestBody Student updatedStudent) {
        try {
            studentService.updateStudent(id, updatedStudent);
            return new ResponseEntity<>("Student with ID " + id + " has been successfully updated.", HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}

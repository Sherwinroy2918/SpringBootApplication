package com.hexaware.SpringBootApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hexaware.SpringBootApplication.entity.Department;
import com.hexaware.SpringBootApplication.entity.Student;
import com.hexaware.SpringBootApplication.repository.DepartmentRepository;
import com.hexaware.SpringBootApplication.repository.StudentRepository;

@Service
public class StudentServiceImplementation implements StudentService {

    private final StudentRepository studentRepo;
    private final DepartmentRepository departmentRepo;

    public StudentServiceImplementation(StudentRepository studentRepo, DepartmentRepository departmentRepo) {
        this.studentRepo = studentRepo;
        this.departmentRepo = departmentRepo;
    }

    @Override
    public Student createUser(Student stud) {
        Optional<Department> existingDept = departmentRepo.findById(stud.getDept().getDeptId());

        if (existingDept.isPresent()) {
            stud.setDept(existingDept.get());
            return studentRepo.save(stud);
        } else {
            throw new IllegalArgumentException("Department with ID " + stud.getDept().getDeptId() + " not found.");
        }
    }

    @Override
    public Student getStudentById(int stuId) {
        Optional<Student> studentId = studentRepo.findById(stuId);
        if (studentId.isPresent()) {
            return studentId.get();
        } else {
            return null;
        }
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }
    
    @Override
    public void deleteStudentById(int stuId) {
        if (!studentRepo.existsById(stuId)) {
            throw new IllegalArgumentException("Student with ID " + stuId + " not found.");
        }
        studentRepo.deleteById(stuId);
    }
    
    @Override
    public Student updateStudent(int id, Student updatedStudent) {
        Optional<Student> existingStudentOptional = studentRepo.findById(id);
        if (existingStudentOptional.isPresent()) {
            Student existingStudent = existingStudentOptional.get();
            existingStudent.setStudentName(updatedStudent.getStudentName());
            existingStudent.setStudentAge(updatedStudent.getStudentAge());
            
            Optional<Department> existingDept = departmentRepo.findById(updatedStudent.getDept().getDeptId());
            if (existingDept.isPresent()) {
                existingStudent.setDept(existingDept.get());
                return studentRepo.save(existingStudent);
            } else {
                throw new IllegalArgumentException("Department with ID " + updatedStudent.getDept().getDeptId() + " not found.");
            }
        } else {
            throw new IllegalArgumentException("Student with ID " + id + " not found.");
        }
    }
}
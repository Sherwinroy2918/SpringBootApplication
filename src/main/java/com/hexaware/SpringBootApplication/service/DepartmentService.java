package com.hexaware.SpringBootApplication.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import com.hexaware.SpringBootApplication.entity.Department;

public interface DepartmentService {

    ResponseEntity<String> createDepartment(Department dept);
    
    List<Department> getAllDepartments();
    
    ResponseEntity<String> getDepartmentById(int deptId);
    
    ResponseEntity<String> updateDepartment(int id, Department updatedDepartment);
    
    ResponseEntity<String> deleteDepartmentById(int deptId);
}
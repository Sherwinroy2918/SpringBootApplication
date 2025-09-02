package com.hexaware.SpringBootApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hexaware.SpringBootApplication.entity.Department;
import com.hexaware.SpringBootApplication.repository.DepartmentRepository;

@Service
public class DepartmentServiceImplementation implements DepartmentService {

    private final DepartmentRepository departmentRepo;

    public DepartmentServiceImplementation(DepartmentRepository departmentRepo) {
        this.departmentRepo = departmentRepo;
    }

    @Override
    public ResponseEntity<String> createDepartment(Department dept) {
        departmentRepo.save(dept);
        return new ResponseEntity<>("Department created successfully.", HttpStatus.CREATED);
    }
    
    @Override
    public List<Department> getAllDepartments() {
        return departmentRepo.findAll();
    }

    @Override
    public ResponseEntity<String> getDepartmentById(int deptId) {
        Optional<Department> departmentOptional = departmentRepo.findById(deptId);
        if (departmentOptional.isPresent()) {
            Department department = departmentOptional.get();
            return new ResponseEntity<>("Department retrieved successfully: " + department.toString(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Department with ID " + deptId + " not found.", HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public ResponseEntity<String> updateDepartment(int id, Department updatedDepartment) {
        Optional<Department> existingDepartmentOptional = departmentRepo.findById(id);
        if (existingDepartmentOptional.isPresent()) {
            Department existingDepartment = existingDepartmentOptional.get();
            existingDepartment.setDeptName(updatedDepartment.getDeptName());
            departmentRepo.save(existingDepartment);
            return new ResponseEntity<>("Department updated successfully.", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Department with ID " + id + " not found.", HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public ResponseEntity<String> deleteDepartmentById(int deptId) {
        if (departmentRepo.existsById(deptId)) {
            departmentRepo.deleteById(deptId);
            return new ResponseEntity<>("Department deleted successfully.", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Department with ID " + deptId + " not found.", HttpStatus.NOT_FOUND);
        }
    }
}
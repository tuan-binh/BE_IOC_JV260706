package org.example.departmentservice.models.services;

import org.example.departmentservice.models.entities.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> getAllDepartments();

    Department getDepartmentById(Long id);
}

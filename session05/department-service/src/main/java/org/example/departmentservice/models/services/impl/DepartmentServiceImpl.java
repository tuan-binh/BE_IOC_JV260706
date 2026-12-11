package org.example.departmentservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.departmentservice.exceptions.DepartmentNotFoundException;
import org.example.departmentservice.models.entities.Department;
import org.example.departmentservice.models.repositories.DepartmentRepository;
import org.example.departmentservice.models.services.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException(id));
    }
}

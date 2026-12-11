package org.example.departmentservice.controllers;

import lombok.RequiredArgsConstructor;
import org.example.departmentservice.models.entities.Department;
import org.example.departmentservice.models.services.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments(
            @RequestHeader(name = "X-Source",required = false) String value
    ) {
        System.out.println("Request header = " + value);
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }
}

package org.example.employeeservice.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.employeeservice.models.dto.requests.EmployeeReq;
import org.example.employeeservice.models.dto.responses.EmployeeRes;
import org.example.employeeservice.models.services.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<EmployeeRes>> findAll() {
        return ResponseEntity.ok(employeeService.findAll());
    }

    @PostMapping
    public ResponseEntity<EmployeeRes> addNewEmployee(@Valid @RequestBody EmployeeReq req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.addNewEmployee(req));
    }
}

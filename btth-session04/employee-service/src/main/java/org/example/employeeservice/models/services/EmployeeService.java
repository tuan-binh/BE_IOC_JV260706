package org.example.employeeservice.models.services;

import org.example.employeeservice.models.dto.requests.EmployeeReq;
import org.example.employeeservice.models.dto.responses.EmployeeRes;

import java.util.List;

public interface EmployeeService {
    List<EmployeeRes> findAll();
    EmployeeRes addNewEmployee(EmployeeReq req);
}

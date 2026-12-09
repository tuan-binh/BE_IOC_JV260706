package org.example.employeeservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.employeeservice.clients.DepartmentClient;
import org.example.employeeservice.models.dto.requests.EmployeeReq;
import org.example.employeeservice.models.dto.responses.DepartmentRes;
import org.example.employeeservice.models.dto.responses.EmployeeRes;
import org.example.employeeservice.models.entities.Employee;
import org.example.employeeservice.models.repositories.EmployeeRepository;
import org.example.employeeservice.models.services.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentClient departmentClient;

    @Override
    public List<EmployeeRes> findAll() {
        return employeeRepository.findAll().stream()
                .map(employee -> {
                    DepartmentRes department = employee.getDepartmentId() != null
                            ? departmentClient.findById(employee.getDepartmentId())
                            : null;
                    return toEmployeeRes(employee, department);
                })
                .toList();
    }

    @Override
    public EmployeeRes addNewEmployee(EmployeeReq req) {
        DepartmentRes department = req.departmentId() != null
                ? departmentClient.findById(req.departmentId())
                : null;

        Employee employee = Employee.builder()
                .name(req.name())
                .dateOfBirth(req.dateOfBirth())
                .departmentId(req.departmentId())
                .build();

        Employee saved = employeeRepository.save(employee);
        return toEmployeeRes(saved, department);
    }

    private EmployeeRes toEmployeeRes(Employee employee, DepartmentRes department) {
        return new EmployeeRes(
                employee.getId(),
                employee.getName(),
                employee.getDateOfBirth(),
                department
        );
    }
}

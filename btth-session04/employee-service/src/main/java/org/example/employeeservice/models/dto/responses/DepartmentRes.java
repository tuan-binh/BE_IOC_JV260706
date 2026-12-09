package org.example.employeeservice.models.dto.responses;

public record DepartmentRes(
        Long id,
        String name,
        String description,
        Integer capacity
) {
}

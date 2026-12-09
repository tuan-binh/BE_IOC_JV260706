package org.example.employeeservice.models.dto.responses;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record EmployeeRes(
        Long id,
        String name,
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate dateOfBirth,
        DepartmentRes department
) {
}

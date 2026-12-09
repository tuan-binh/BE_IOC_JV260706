package org.example.employeeservice.clients;

import org.example.employeeservice.models.dto.responses.DepartmentRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "department-service",
        path = "/api/v1/departments"
)
public interface DepartmentClient {

    @GetMapping("/{id}")
    DepartmentRes findById(@PathVariable Long id);

}

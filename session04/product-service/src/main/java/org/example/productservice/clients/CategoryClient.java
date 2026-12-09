package org.example.productservice.clients;

import org.example.productservice.models.dto.responses.CategoryRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        // Tên của dịch vụ gọi đến (serviceId)
        name = "category-service",
        path = "/api/v1/categories"
)
public interface CategoryClient {

    @GetMapping("/{id}")
    CategoryRes findById(@PathVariable Long id);

    // ...

}

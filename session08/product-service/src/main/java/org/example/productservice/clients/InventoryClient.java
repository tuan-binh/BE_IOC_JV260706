package org.example.productservice.clients;

import org.example.productservice.models.dto.responses.InventoryRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "inventory-service",
        path = "/api/v1/inventories"
)
public interface InventoryClient {

    @GetMapping("/{productId}")
    InventoryRes findByProductId(@PathVariable Long productId);

}

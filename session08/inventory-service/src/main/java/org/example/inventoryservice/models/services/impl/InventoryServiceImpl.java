package org.example.inventoryservice.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.inventoryservice.exceptions.HttpNotFoundException;
import org.example.inventoryservice.models.entities.Inventory;
import org.example.inventoryservice.models.repositories.InventoryRepository;
import org.example.inventoryservice.models.services.InventoryService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository inventoryRepository;

    @Override
    public Inventory findByProductId(Long productId) {
        return inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new HttpNotFoundException("Inventory not found with product id = " + productId));
    }
}

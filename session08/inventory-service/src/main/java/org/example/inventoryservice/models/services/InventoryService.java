package org.example.inventoryservice.models.services;

import org.example.inventoryservice.models.entities.Inventory;

public interface InventoryService {

    Inventory findByProductId(Long productId);

}

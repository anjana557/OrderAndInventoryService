package com.example.OrderAndInventoryServices1.service;

import com.example.OrderAndInventoryServices1.entity.Inventory;
import org.springframework.stereotype.Service;

@Service
public interface InventoryService {
    // Get inventory record for a product. Throws ResourceNotFoundException if not present.
    Inventory getByProductId(Long productId);
    // Reduce stock in a transactional way. Throws OutOfStockException if insufficient.
    Inventory reduceStock(Long productId, int qty);
    Inventory addInventory(Inventory inventory);
}

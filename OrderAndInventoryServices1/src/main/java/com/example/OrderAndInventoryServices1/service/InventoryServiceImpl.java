package com.example.OrderAndInventoryServices1.service;

import com.example.OrderAndInventoryServices1.exception.OutOfStockException;
import com.example.OrderAndInventoryServices1.exception.ResourceNotFoundException;
import com.example.OrderAndInventoryServices1.entity.Inventory;
import com.example.OrderAndInventoryServices1.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService{

    private final InventoryRepository inventoryRepository;
    @Override
    public Inventory getByProductId(Long productId) {
        Inventory byProductId = inventoryRepository.findByProductId(productId);
        if (byProductId == null){
            throw new ResourceNotFoundException("Inventory not found for productId: "+ productId);
        }
        return byProductId;
    }

    @Override
    @Transactional
    public Inventory reduceStock(Long productId, int qty) {
        Inventory byProductId = inventoryRepository.findByProductId(productId);
        if (byProductId == null){
            throw  new ResourceNotFoundException("Inventory record not found for productId: "+productId);
        }
        // check quantity
        if (byProductId.getQuantity() < qty){
            // Throwing RuntimeException -> transaction rollback
            throw new OutOfStockException("Insufficient stock for productId: "+productId);
        }
         byProductId.setQuantity(byProductId.getQuantity() - qty);
        return inventoryRepository.save(byProductId);
    }

    @Override
    public Inventory addInventory(Inventory inventory) {
        Inventory byProductId = inventoryRepository.findByProductId(inventory.getProductId());
        if (byProductId != null){
            byProductId.setQuantity(byProductId.getQuantity()+ inventory.getQuantity());
            return inventoryRepository.save(byProductId);
        }
        return inventoryRepository.save(inventory);

    }
}

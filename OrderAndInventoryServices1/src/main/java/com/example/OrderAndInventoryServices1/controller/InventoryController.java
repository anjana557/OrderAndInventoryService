package com.example.OrderAndInventoryServices1.controller;

import com.example.OrderAndInventoryServices1.entity.Inventory;
import com.example.OrderAndInventoryServices1.requestDto.inventoryRequest.ReduceRequest;
import com.example.OrderAndInventoryServices1.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping("/{productId}")
    public ResponseEntity<Inventory> getByProductId(@PathVariable Long productId){
        return ResponseEntity.ok(inventoryService.getByProductId(productId));
    }

    @PutMapping("/reduce")
    public ResponseEntity<Inventory> reduce(@Valid @RequestBody ReduceRequest req){
        Inventory updated = inventoryService.reduceStock(req.getProductId(),req.getQty());
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/add")
    public ResponseEntity<Inventory> addInventory(@RequestBody Inventory req){
        return ResponseEntity.ok(inventoryService.addInventory(req));
    }
}

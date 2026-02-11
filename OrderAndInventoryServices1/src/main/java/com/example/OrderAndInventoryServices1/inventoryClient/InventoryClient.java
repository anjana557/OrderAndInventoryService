package com.example.OrderAndInventoryServices1.inventoryClient;

import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "inventory-client", url = "http://localhost:8080")
public interface InventoryClient {
    @PutMapping("/inventory/reduce")
    abstract Object reduceStock(@RequestBody ReduceRequest request);

    @Data
    public static class ReduceRequest{
        private Long productId;
        private int qty;

    }
}

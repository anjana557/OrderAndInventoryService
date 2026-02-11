package com.example.OrderAndInventoryServices1.requestDto.inventoryRequest;

import lombok.Data;

@Data
public class ReduceRequest {
    private Long productId;
    private int qty;


}

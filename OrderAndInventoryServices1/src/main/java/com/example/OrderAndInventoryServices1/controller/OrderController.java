package com.example.OrderAndInventoryServices1.controller;

import com.example.OrderAndInventoryServices1.entity.OrderEntity;
import com.example.OrderAndInventoryServices1.repository.OrderRepository;
import com.example.OrderAndInventoryServices1.requestDto.orderRequest.OrderRequestDto;
import com.example.OrderAndInventoryServices1.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    @PostMapping("/place")
    public ResponseEntity<String> place(@Valid @RequestBody OrderRequestDto request){
        String resp = orderService.placeOrder(request);
        if (resp.startsWith("Order placed")){
            return ResponseEntity.ok(resp);
        }else {
            return ResponseEntity.badRequest().body(resp);
        }
    }

    @GetMapping
    public ResponseEntity<List<OrderEntity>> getAllOrders(){
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderEntity> getOrderById(@PathVariable Long id){
        return ResponseEntity.ok(orderService.getOrderById(id));
    }
}

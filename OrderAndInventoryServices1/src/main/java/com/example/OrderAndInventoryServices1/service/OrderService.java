package com.example.OrderAndInventoryServices1.service;

import com.example.OrderAndInventoryServices1.entity.OrderEntity;
import com.example.OrderAndInventoryServices1.requestDto.orderRequest.OrderRequestDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OrderService {
    String placeOrder(OrderRequestDto request);
    List<OrderEntity> getAllOrders();
    OrderEntity getOrderById(Long id);
}

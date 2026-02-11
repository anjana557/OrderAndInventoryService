package com.example.OrderAndInventoryServices1.service;

import com.example.OrderAndInventoryServices1.entity.OrderEntity;
import com.example.OrderAndInventoryServices1.inventoryClient.InventoryClient;
import com.example.OrderAndInventoryServices1.repository.OrderRepository;
import com.example.OrderAndInventoryServices1.requestDto.orderRequest.OrderRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

   private final OrderRepository orderRepository;
   private final InventoryClient inventoryClient;
    @Override
    public String placeOrder(OrderRequestDto request) {
        try {
            // Build Feign request DTO
            InventoryClient.ReduceRequest r = new InventoryClient.ReduceRequest();
            r.setProductId(request.getProductId());
            r.setQty(request.getQty());

            // Call inventory service (may throw exception if out of stock)
            inventoryClient.reduceStock(r);

            // If inventory reduce succeeded, save order as SUCCESS

            OrderEntity order = new OrderEntity(request.getProductId(), request.getQty(), "SUCCESS");
            orderRepository.save(order);
            return "Order placed successfully";
        }catch (Exception e) {
            OrderEntity order = new OrderEntity(request.getProductId(), request.getQty(), "FAILED");
            orderRepository.save(order);
            // return message for client
            return "Order failed: " +e.getMessage();
        }
    }

    @Override
    public List<OrderEntity> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public OrderEntity getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Order not found:"+id));

    }
}

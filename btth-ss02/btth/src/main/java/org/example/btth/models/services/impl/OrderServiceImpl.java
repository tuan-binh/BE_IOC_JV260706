package org.example.btth.models.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.btth.exceptions.ResourceNotFoundException;
import org.example.btth.models.constants.OrderStatus;
import org.example.btth.models.dto.requests.CreateOrderRequest;
import org.example.btth.models.dto.responses.OrderResponse;
import org.example.btth.models.entities.Order;
import org.example.btth.models.mappers.OrderMapper;
import org.example.btth.models.repositories.OrderRepository;
import org.example.btth.models.services.OrderService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        return orderMapper.toResponse(order);
    }

    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {
        Order order = orderMapper.toEntity(request);
        order.setStatus(OrderStatus.PENDING);
        order.setIsDeleted(false);
        order.setCreatedAt(LocalDateTime.now());
        order = orderRepository.save(order);
        return orderMapper.toResponse(order);
    }
}

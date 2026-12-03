package org.example.btth.models.services;

import org.example.btth.models.dto.requests.CreateOrderRequest;
import org.example.btth.models.dto.responses.OrderResponse;

public interface OrderService {
    // 1. Lấy order theo id
    OrderResponse getOrderById(Long id);

    // 2. Thêm mới order
    OrderResponse createOrder(CreateOrderRequest request);
}
